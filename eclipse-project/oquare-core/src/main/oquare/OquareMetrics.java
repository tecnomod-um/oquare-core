package oquare;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;


import org.mindswap.pellet.jena.PelletReasonerFactory;

import com.hp.hpl.jena.ontology.AllValuesFromRestriction;
import com.hp.hpl.jena.ontology.OntClass;
import com.hp.hpl.jena.ontology.OntModel;
import com.hp.hpl.jena.ontology.OntProperty;
import com.hp.hpl.jena.ontology.Restriction;
import com.hp.hpl.jena.ontology.SomeValuesFromRestriction;
import com.hp.hpl.jena.ontology.UnionClass;
import com.hp.hpl.jena.rdf.model.ModelFactory;
import com.hp.hpl.jena.rdf.model.RDFNode;
import com.hp.hpl.jena.rdf.model.Resource;
import com.hp.hpl.jena.rdf.model.Statement;
import com.hp.hpl.jena.rdf.model.StmtIterator;
import com.hp.hpl.jena.util.iterator.ExtendedIterator;

//TODO escribir documentacion
//TODO escribir junit
public class OquareMetrics
{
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
	
	private OquareMetrics() {
		
	}
	
	public OquareMetrics(String ontologia){
		clases = new ArrayList<String>();
		restricciones = new ArrayList<String>();
		padresDirectos = new ArrayList<OntClass>();
		this.ontologia = ModelFactory.createOntologyModel( PelletReasonerFactory.THE_SPEC );
		this.ontologia.read( ontologia );	
		//Recorrido por la ontologia
		Iterator hijosDirectos = this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").listSubClasses(true);
		while (hijosDirectos.hasNext()){
			hijosDirectos.next();
			sumaRelacionesThing++;
		}
		sumaRelacionesClase=sumaRelacionesThing;
		Iterator hijos = this.ontologia.getOntClass("http://www.w3.org/2002/07/owl#Thing").listSubClasses(false);
		while (hijos.hasNext()){
			OntClass hijo =(OntClass)hijos.next();
			if (!clases.contains(hijo.getLocalName())) clases.add(hijo.getLocalName());
			BuscadorProfundidad(hijo,1);
			/*if (hijo.toString().contains("http://www.w3.org/2002/07/owl") == false)*/{
				/*Iterator anotaciones = hijo.listComments(null);
				while (anotaciones.hasNext()){
					RDFNode recurso = (RDFNode)anotaciones.next();
					sumaAnotaciones++;
				}
				anotaciones = hijo.listLabels(null);
				while (anotaciones.hasNext()){
					RDFNode recurso = (RDFNode)anotaciones.next();
					sumaAnotaciones++;
				}*/
				//System.out.println("PROPIEDADES- INICIO:"+hijo.toString());
				
				StmtIterator propiedades = hijo.listProperties();
				String valor="";
				while (propiedades.hasNext()){ // se procesa cada propiedad
					valor="";
					Statement propiedad=propiedades.nextStatement();
					RDFNode valorObjeto=propiedad.getObject();
					/*if(valorObjeto.isLiteral()){
						valor=valorObjeto.toString();
					}else{
						if(valorObjeto.isURIResource()){
							valor=valorObjeto.toString();
						}else{
							if(valorObjeto.isResource()&&(!valorObjeto.isAnon())){ // este el caso de las restricciones some /only
								Resource recurso= (Resource) (valorObjeto.asResource());
								valor+=" ";
								StmtIterator propiedades2 = recurso.listProperties();
								while (propiedades2.hasNext()){
									Statement propiedad2=propiedades2.nextStatement();
									Resource res=propiedad2.getSubject();
									valor=res.asNode().toString();
									valor+="<propiedad="+propiedad2.getPredicate().toString()+" valor="+propiedad2.getObject().toString()+">\t";
								}*/
							/*}else{
								if(valorObjeto.isAnon()&&valorObjeto.canAs(OntClass.class)){
									valor+=" ";
									OntClass anonymousClass = (OntClass) valorObjeto.as(OntClass.class);
									if(anonymousClass.isRestriction()){
										Restriction restriction = anonymousClass.asRestriction();
										OntProperty opRestriction = restriction.getOnProperty();
										valor+="<Restriction Property = "+opRestriction.getLocalName()+" ";
										if(restriction.isCardinalityRestriction()){
											CardinalityRestriction cr = restriction.asCardinalityRestriction();
											valor+="<Cardinality restriction = "+cr.getCardinality()+">";
										}
										if(restriction.isAllValuesFromRestriction()){
											AllValuesFromRestriction avfr = restriction.asAllValuesFromRestriction();
											Resource resourceRestriction = avfr.getAllValuesFrom();
											if(resourceRestriction.canAs(UnionClass.class)){
												UnionClass uc = (UnionClass) resourceRestriction.as(UnionClass.class);
												valor+="<AllValuesFromRestriction = ";
												ExtendedIterator eioc = uc.listOperands();
												while(eioc.hasNext()){
													OntClass oceioc = (OntClass) eioc.next();
													valor+=oceioc.getLocalName()+",";
												}
												valor+=">";
											}else{
												valor+="<AllValuesFromRestriction = "+resourceRestriction.getLocalName()+">";
											}
										}
										if(restriction.isHasValueRestriction()){
											HasValueRestriction hvr = restriction.asHasValueRestriction();
											RDFNode hvrnode = hvr.getHasValue();
											valor+="<HasValueRestriction = "+hvrnode.toString()+">";
										}
										if(restriction.isMaxCardinalityRestriction()){
											MaxCardinalityRestriction mcr = restriction.asMaxCardinalityRestriction();
											valor+="<MaxCardinalityRestriction = "+mcr.getMaxCardinality()+">";
										}
										if(restriction.isMinCardinalityRestriction()){
											MinCardinalityRestriction mcr = restriction.asMinCardinalityRestriction();
											valor+="<MinCardinalityRestriction = "+mcr.getMinCardinality()+">";
										}
										if(restriction.isSomeValuesFromRestriction()){
											SomeValuesFromRestriction svfr = restriction.asSomeValuesFromRestriction();
											Resource resourceRestriction = svfr.getSomeValuesFrom();
											if(resourceRestriction.canAs(UnionClass.class)){
												UnionClass uc = (UnionClass) resourceRestriction.as(UnionClass.class);
												valor+="<SomeValuesFromRestriction = ";
												ExtendedIterator eioc = uc.listOperands();
												while(eioc.hasNext()){
													OntClass oceioc = (OntClass) eioc.next();
													valor+=oceioc.getLocalName()+",";
												}
												valor+=">";
											}else{
												valor+="<SomeValuesFromRestriction = "+resourceRestriction.getLocalName()+">";
											}
										}
										valor+=">";
									}else{
										OntResource oresaux = (OntResource) valorObjeto.as(OntResource.class);
										StmtIterator propiedades2 = oresaux.listProperties();
										while(propiedades2.hasNext()){
											Statement propiedad2=propiedades2.nextStatement();
											Resource res=propiedad2.getSubject();
											valor=res.asNode().toString();
											valor+="<propiedad="+propiedad2.getPredicate().toString()+" valor="+propiedad2.getObject().toString()+">";
										}
									}
									//System.out.println("propiedad="+propiedad.getPredicate().toString()+"\n\t"+valor);									
								}else{
									valor=valorObjeto.toString();
								}
							}
						}
					}*/
					//System.out.println("propiedad=" +propiedad.getPredicate().toString()+"  valor="+valor);
					if (propiedad.getPredicate().toString().contains("#subClassOf"))
					{
						numeroPropiedades++;
						if(valorObjeto.isAnon()&&valorObjeto.canAs(OntClass.class))
						{
							OntClass anonymousClass = (OntClass) valorObjeto.as(OntClass.class);
							if(anonymousClass.isRestriction())
							{
								Restriction restriction = anonymousClass.asRestriction();
								OntProperty opRestriction = restriction.getOnProperty();
								if(restriction.isAllValuesFromRestriction()){
											AllValuesFromRestriction avfr = restriction.asAllValuesFromRestriction();
											Resource resourceRestriction = avfr.getAllValuesFrom();
											if(resourceRestriction.canAs(UnionClass.class)){
												UnionClass uc = (UnionClass) resourceRestriction.as(UnionClass.class);
												ExtendedIterator eioc = uc.listOperands();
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
												ExtendedIterator eioc = uc.listOperands();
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
				
				
				/*Iterator propiedades = hijo.listDeclaredProperties(false);
				while (propiedades.hasNext())
				{
					OntProperty propiedad=(OntProperty)propiedades.next();
					System.out.println(hijo.toString()+" : "+propiedad.toString());
					numeroPropiedades++;
				}*/
				
				numeroClases++;
			
				
				
				//System.out.println("PROPIEDADES- FIN");
				//System.out.println("Numero de propiedades: "+numeroPropiedades);
				
				Iterator nietos = hijo.listSubClasses(true);
				OntClass nieto = null;
				try
				{
					nieto = (OntClass)nietos.next();
				}
				catch (java.util.NoSuchElementException nsee)
				{
					
				}
				if ((nieto==null))//||(nieto.toString().contains("http://www.w3.org/2002/07/owl#Nothing") == false))
				{
					//System.out.println(hijo.toString());
					numeroClasesHoja++;
					BuscadorCaminos(hijo);
					Iterator padresHoja = hijo.listSuperClasses(true); //ANTES PONIA FALSE
					while (padresHoja.hasNext())
					{
						OntClass padreHoja = (OntClass)padresHoja.next();
						sumaPadresDirectosClasesHoja++;
					}
				}
				else
				{
					sumaRelacionesClase++;
					while(nietos.hasNext())
					{
						nieto = (OntClass)nietos.next();
						sumaRelacionesClase++;
					}
				}
				Iterator padres = hijo.listSuperClasses(true); //ANTES PONIA FALSE
				contadorTemporal=0;
				while (padres.hasNext())
					{
						OntClass padre = (OntClass)padres.next();
						//System.out.println(padre.toString());
						//SI padre NO est� en la lista
						if (!padresDirectos.contains(padre))
						{
							//A�adir padre a la lista
							padresDirectos.add(padre);
							sumaPadresDirectosClases++;
							contadorTemporal++;
							if (contadorTemporal==2)
								numeroClasesMasDeUnPadreDirecto++;
						}
					}
				Iterator instancias = hijo.listInstances();
				while (instancias.hasNext())
				{
					instancias.next();
					numeroTotalDeInstancias++;
				}
			}
		}
		Iterator<String> recorridoRestricciones = restricciones.listIterator();
		while (recorridoRestricciones.hasNext())
		{
			String s = (String)recorridoRestricciones.next();
			if (!clases.contains(s)) sumaAtributos++;
		}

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
		Iterator padres = nodo.listSuperClasses(true);
		while (padres.hasNext())
		{
			OntClass padre=(OntClass)padres.next();
			BuscadorCaminos(padre);
		}
	}
	
	public void BuscadorProfundidad(OntClass nodo, int profundidad)
	{
		if (profundidadMaxima<profundidad) profundidadMaxima=profundidad;
		Iterator hijos = nodo.listSubClasses(true);
		while (hijos.hasNext())
		{
			OntClass hijo=(OntClass)hijos.next();
			BuscadorProfundidad(hijo,profundidad+1);
		}
	}
	
	public double getANOnto(){
		
		return (double)sumaAnotaciones/(double)numeroClases;
			
	}
	
	public double getAROnto(){
		
		return (double)sumaAtributos/(double)numeroClases;
			
	}
	
	public double getCBOOnto(){
		
		return (double)sumaPadresDirectosClases/(double)(numeroClases-sumaRelacionesThing);
		
	}
	
	public double getCROnto(){
		
		return (double)numeroTotalDeInstancias/(double)numeroClases;
		
	}
	
	public double getDITOnto(){

		return (double)profundidadMaxima;

	}
	
	public double getINROnto(){
		
		return (double)sumaRelacionesClase/(double)numeroClases;
			
	}
	
	public double getLCOMOnto(){
		
		return (double)sumaCaminosHojaHastaThing/(double)numeroCaminosTotales;
		
	}
	
	public double getNACOnto(){
		
		return (double)sumaPadresDirectosClases/(double)numeroClases;
		
	}			
	
	public double getNOCOnto(){
		
		return (double)sumaRelacionesClase/(double)(numeroClases-sumaRelacionesThing);
			
	}
	
	public double getNOMOnto(){
		
		return (double)numeroPropiedades/(double)numeroClases;
			
	}

	public double getRFCOnto(){
		
		return (double)(numeroPropiedades+sumaPadresDirectosClases)/(double)(numeroClases-sumaRelacionesThing);
			
	}
	
	public double getRROnto(){
		
		return (double)numeroPropiedades/(double)(sumaRelacionesClase + numeroClases);
		
	}
	
	public double getTMOnto(){
		
		return (double)sumaRelacionesClase/(double)(numeroClases-numeroClasesMasDeUnPadreDirecto);
			
	}
	
	public double getWMCOnto(){

		return (double)(numeroPropiedades+sumaRelacionesClase)/(double)numeroClases;
	
	}
	
	public int getNumeroClases() {
		return numeroClases;
	}

	public int getNumeroClasesHoja() {
		return numeroClasesHoja;
	}

	public int getNumeroPropiedades() {
		return numeroPropiedades;
	}

	public int getSumaPadresDirectosClasesHoja() {
		return sumaPadresDirectosClasesHoja;
	}

	public int getSumaPadresDirectosClases() {
		return sumaPadresDirectosClases;
	}

	public int getSumaCaminosHojaHastaThing() {
		return sumaCaminosHojaHastaThing;
	}

	public int getNumeroCaminosTotales() {
		return numeroCaminosTotales;
	}

	public int getNumeroClasesMasDeUnPadreDirecto() {
		return numeroClasesMasDeUnPadreDirecto;
	}

	public int getNumeroTotalDeInstancias() {
		return numeroTotalDeInstancias;
	}

	public int getSumaRelacionesClase() {
		return sumaRelacionesClase;
	}

	public int getSumaRelacionesThing() {
		return sumaRelacionesThing;
	}

	public int getSumaAnotaciones() {
		return sumaAnotaciones;
	}

	public int getSumaAtributos() {
		return sumaAtributos;
	}

	public int getProfundidadMaxima() {
		return profundidadMaxima;
	}
	
}