package oquare.modification;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;

import oquare.owlapi.metrics.performance.PerformanceMetrics;

import org.mindswap.pellet.jena.PelletReasonerFactory;

import com.hp.hpl.jena.ontology.AllValuesFromRestriction;
import com.hp.hpl.jena.ontology.OntClass;
import com.hp.hpl.jena.ontology.OntModel;
import com.hp.hpl.jena.ontology.OntResource;
import com.hp.hpl.jena.ontology.Restriction;
import com.hp.hpl.jena.ontology.SomeValuesFromRestriction;
import com.hp.hpl.jena.ontology.UnionClass;
import com.hp.hpl.jena.rdf.model.ModelFactory;
import com.hp.hpl.jena.rdf.model.RDFNode;
import com.hp.hpl.jena.rdf.model.Resource;
import com.hp.hpl.jena.rdf.model.Statement;
import com.hp.hpl.jena.rdf.model.StmtIterator;
import com.hp.hpl.jena.util.iterator.ExtendedIterator;

public class OquareBasicMetrics_Jena implements OquareBasicMetrics {
	
	private PerformanceMetrics performance = null;
	private JenaMetricJustification justification = new JenaMetricJustification();
	
	private OntModel ontologia;
	private int contadorTemporal=0;

	private int numeroClases = 0; //Ci
	private int numeroClasesHoja = 0; //CLeafi
	private int numeroPropiedades = 0; //PCi
	private int sumaPadresDirectosClasesHoja = 0; //SupLeafi
	private int sumaPadresDirectosClases = 0; //SupCi
	private int sumaCaminosHojaHastaThing = 0; //PathCLeafi
	private int numeroCaminosTotales = 0; //m
	private int numeroClasesMasDeUnPadreDirecto = 0; //CPCi
	private int numeroTotalDeInstancias = 0; //ICi
	private int sumaRelacionesClase = 0; //RCi
	private int sumaRelacionesThing = 0; //RThing
	private int sumaAnotaciones = 0;  // AnCi
	private int sumaAtributos = 0; //AttCi
	private int profundidadMaxima = 0;
	
	private List<String> restricciones;
	private List<String> clases;
	private List<OntClass> padresDirectos;
	
	@SuppressWarnings("unused")
	private OquareBasicMetrics_Jena() {
		// javax.bind...
	}
	
	public OquareBasicMetrics_Jena(String ontologia){
				
		long oquareMetricsInitialTime = System.currentTimeMillis();
		
		// Create the object with the performance
		this.performance = new PerformanceMetrics();
		
		clases = new ArrayList<String>();
		restricciones = new ArrayList<String>();
		padresDirectos = new ArrayList<OntClass>();
		this.ontologia = ModelFactory.createOntologyModel( PelletReasonerFactory.THE_SPEC );
		this.ontologia.read( ontologia );	
		//Recorrido por la ontologia
		
		ExtendedIterator<OntClass> hijosDirectos = this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").listSubClasses(true);
		while (hijosDirectos.hasNext()){
			Object hijoActual = hijosDirectos.next();
			sumaRelacionesThing++;
			if ( ! justification.sumaRelacionesClase.containsKey(this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing"))) {
				justification.sumaRelacionesClase.put(this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").toString(), new LinkedList<String>());
			}
			justification.sumaRelacionesClase.get(this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").toString()).add(hijoActual.toString());
		}
		sumaRelacionesClase=sumaRelacionesThing;
		ExtendedIterator<OntClass> hijos = this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").listSubClasses(false);
		while (hijos.hasNext()){
			OntClass hijo =(OntClass)hijos.next();
			if (!clases.contains(hijo.getLocalName())) clases.add(hijo.getLocalName());
			BuscadorProfundidad(hijo,1);
			{
				//System.out.println("PROPIEDADES- INICIO:"+hijo.toString());
				
				StmtIterator propiedades = hijo.listProperties();
				//System.out.println("PROPIEDADES- NUMERO TOTAL:"+propiedades.toSet().size());	
				while (propiedades.hasNext()){ // se procesa cada propiedad
					Statement propiedad=propiedades.nextStatement();
					RDFNode valorObjeto=propiedad.getObject();
					
				//	System.out.println("<"+hijo.toString()+";" +propiedad.getPredicate().toString()+";"+valor);
					if (!propiedad.getPredicate().toString().contains("#subClassOf"))
					{
				//		System.out.println("<"+hijo.toString()+";" +propiedad.getPredicate().toString()+";"+valorObjeto.toString()+">");
						justification.propiedades.add(propiedad.toString());
						numeroPropiedades++;
						if(valorObjeto.isAnon()&&valorObjeto.canAs(OntClass.class))
						{
							OntClass anonymousClass = (OntClass) valorObjeto.as(OntClass.class);
							if(anonymousClass.isRestriction())
							{
								Restriction restriction = anonymousClass.asRestriction();
								//OntProperty opRestriction = restriction.getOnProperty();
								if(restriction.isAllValuesFromRestriction()){
											AllValuesFromRestriction avfr = restriction.asAllValuesFromRestriction();
											Resource resourceRestriction = avfr.getAllValuesFrom();
											if(resourceRestriction.canAs(UnionClass.class)){
												UnionClass uc = (UnionClass) resourceRestriction.as(UnionClass.class);
												ExtendedIterator<? extends OntClass> eioc = uc.listOperands();
												while(eioc.hasNext()){
													OntClass oceioc = (OntClass) eioc.next();
													restricciones.add(oceioc.getLocalName());
												}
											}else{
												restricciones.add(resourceRestriction.getLocalName());
											}
										}
										if(restriction.isSomeValuesFromRestriction()){
											SomeValuesFromRestriction svfr = restriction.asSomeValuesFromRestriction();
											Resource resourceRestriction = svfr.getSomeValuesFrom();
											if(resourceRestriction.canAs(UnionClass.class)){
												UnionClass uc = (UnionClass) resourceRestriction.as(UnionClass.class);
												ExtendedIterator<? extends OntClass> eioc = uc.listOperands();
												while(eioc.hasNext()){
													OntClass oceioc = (OntClass) eioc.next();
													restricciones.add(oceioc.getLocalName());
												}
											}else{
												restricciones.add(resourceRestriction.getLocalName());
											}
										}
							}
						}
					}
					else if ((propiedad.getPredicate().toString().contains("#label")) || (propiedad.getPredicate().toString().contains("#comment")))
						sumaAnotaciones++;
				}
			
				//System.exit(0);
				
				
				
				numeroClases++;
			
				
				
				//System.out.println("PROPIEDADES- FIN");
				//System.out.println("Numero de propiedades: "+numeroPropiedades);
				
				ExtendedIterator<OntClass> nietos = hijo.listSubClasses(true);
				OntClass nieto = null;
				try
				{
					nieto = (OntClass)nietos.next();
				}
				catch (java.util.NoSuchElementException nsee)
				{
					
				}
			//	System.out.println("nodo hoja:"+hijo.toString());
				//if ((nieto==null))//||(nieto.toString().contains("http://www.w3.org/2002/07/owl#Nothing") == false))
				if ( (hijo.toString().contains("http://www.w3.org/2002/07/owl#Nothing") == false) && (nieto.toString().contains("http://www.w3.org/2002/07/owl#Nothing") == true))
					
				{
					//System.out.println("nodo hoja:"+hijo.toString());
					//System.out.println(hijo.toString());
					numeroClasesHoja++;
					BuscadorCaminos(hijo);
					ExtendedIterator<OntClass> padresHoja = hijo.listSuperClasses(true); //ANTES PONIA FALSE
					while (padresHoja.hasNext())
					{
						//OntClass padreHoja = (OntClass)padresHoja.next();
						padresHoja.next();
						sumaPadresDirectosClasesHoja++;
					}
				}
				else
				{
					if ( ! justification.sumaRelacionesClase.containsKey(hijo.toString())) {
						justification.sumaRelacionesClase.put(hijo.toString(), new LinkedList<String>());
					}
					if ( nieto == null ) {
						justification.sumaRelacionesClase.get(hijo.toString()).add("null");
					}
					else {
						justification.sumaRelacionesClase.get(hijo.toString()).add(nieto.toString());
					}
					sumaRelacionesClase++;
					while(nietos.hasNext())
					{
						nieto = (OntClass)nietos.next();
						if ( ! justification.sumaRelacionesClase.containsKey(hijo.toString())) {
							justification.sumaRelacionesClase.put(hijo.toString(), new LinkedList<String>());
						}
						justification.sumaRelacionesClase.get(hijo.toString()).add(nieto.toString());
						sumaRelacionesClase++;
					}
				}
				ExtendedIterator<OntClass> padres = hijo.listSuperClasses(true); //ANTES PONIA FALSE
				contadorTemporal=0;
				while (padres.hasNext())
					{
						OntClass padre = (OntClass)padres.next();
						//System.out.println(padre.toString());
						//SI padre NO est� en la lista
						if (!padresDirectos.contains(padre))
						{
							//A�adir padre a la lista
							if ( ! justification.padredDirectosClases.containsKey(hijo.toString()) ) {
								justification.padredDirectosClases.put(hijo.toString(), new LinkedList<String>());
							}
							justification.padredDirectosClases.get(hijo.toString()).add(padre.toString());
							padresDirectos.add(padre);
							sumaPadresDirectosClases++;
							contadorTemporal++;
							if (contadorTemporal==2){
								justification.clasesMasDeUnPadreDirecto.add(hijo.toString());
								numeroClasesMasDeUnPadreDirecto++;
							}
						}
					}
				ExtendedIterator<? extends OntResource> instancias = hijo.listInstances();
				while (instancias.hasNext())
				{
					Object currentInst = instancias.next();
					justification.instancias.add(currentInst.toString());
					numeroTotalDeInstancias++;
				}
			}
		}
		Iterator<String> recorridoRestricciones = restricciones.listIterator();
		while (recorridoRestricciones.hasNext())
		{
			String s = (String)recorridoRestricciones.next();
			if (!clases.contains(s)) {sumaAtributos++; System.out.println("PROPIEDADES-atributos:"+sumaAtributos); };
		}
		
		// Register the execution time
		long oquareMetricsFinalTime = System.currentTimeMillis();
		performance.setOquareExecutionTime(oquareMetricsFinalTime-oquareMetricsInitialTime);

	}
	
	public void BuscadorCaminos(OntClass nodo)
	{
		//PathCLeafi = Suma de aritas desde todos los nodos hoja hasta Thing		
		sumaCaminosHojaHastaThing++;
		//m = Cada vez que un padre es Thing sumo 1
		if (nodo.toString().contains("http://www.w3.org/2002/07/owl#Thing"))
		{
			numeroCaminosTotales++;
			return;
		}
		ExtendedIterator<OntClass> padres = nodo.listSuperClasses(true);
		while (padres.hasNext())
		{
			OntClass padre=(OntClass)padres.next();
			BuscadorCaminos(padre);
		}
	}
	
	public void BuscadorProfundidad(OntClass nodo, int profundidad)
	{
		if (profundidadMaxima<profundidad) profundidadMaxima=profundidad;
		ExtendedIterator<OntClass> hijos = nodo.listSubClasses(true);
		while (hijos.hasNext())
		{
			OntClass hijo=(OntClass)hijos.next();
			BuscadorProfundidad(hijo,profundidad+1);
		}
	}
	
	@XmlElement
	public int getNumeroClases() {
		return numeroClases;
	}

	@XmlElement
	public int getNumeroClasesHoja() {
		return numeroClasesHoja;
	}

	@XmlElement
	public int getNumeroDeUsosPropiedades() {
		return numeroPropiedades;
	}

	@XmlElement
	public int getSumaPadresDirectosClasesHoja() {
		return sumaPadresDirectosClasesHoja;
	}

	@XmlElement
	public int getSumaPadresDirectosClases(Boolean inInferredModel) {
		if (inInferredModel ) {
			return sumaPadresDirectosClases;
		}
		else {
			return -1;
		}
	}

	@XmlElement
	public int getSumaLongitudCaminosHojaHastaThing() {
		return sumaCaminosHojaHastaThing;
	}

	@XmlElement
	public int getNumeroCaminosTotales() {
		return numeroCaminosTotales;
	}

	@XmlElement
	public int getNumeroClasesMasDeUnPadreDirecto(Boolean inInferredModel) {
		if ( inInferredModel ) {
			return numeroClasesMasDeUnPadreDirecto;
		}
		else {
			return -1;
		}
	}

	@XmlElement
	public int getNumeroTotalDeInstancias() {
		return numeroTotalDeInstancias;
	}

	@XmlElement
	public int getSumaRelacionesClase() {
		return sumaRelacionesClase;
	}

	@XmlElement
	public int getSumaRelacionesThing() {
		return sumaRelacionesThing;
	}

	@XmlElement
	public int getSumaAnotaciones() {
		return sumaAnotaciones;
	}

	@XmlElement
	public int getSumaAtributos() {
		return sumaAtributos;
	}

	@XmlElement
	public int getProfundidadMaxima(Boolean inInferredModel) {
		if (inInferredModel ) {
			return profundidadMaxima;
		}
		else {
			return -1;
		}
	}
	
	// OTHER GETTERS
	
	public JenaMetricJustification getJustification() {
		return justification;
	}
	
	public PerformanceMetrics getPerformance() {
		return performance;
	}

	@Override
	public int getNumeroClasesDefinidas() {
		return -1;
	}

	@Override
	public int getNumeroClasesDisjuntas() {
		return -1;
	}

	@Override
	public int getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(Boolean inInferredModel) {
		return -1;
	}

	@Override
	public int getNumberOfCycles(Boolean inInferredModel) {
		return -1;
	}
	
}
