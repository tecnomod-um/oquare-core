package oquare;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.validator.routines.UrlValidator;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.neo4j.graphdb.Transaction;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.io.FileDocumentSource;
import org.semanticweb.owlapi.io.IRIDocumentSource;
import org.semanticweb.owlapi.io.OWLOntologyDocumentSource;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.MissingImportHandlingStrategy;
import org.semanticweb.owlapi.model.OWLAnnotation;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLIndividual;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyIRIMapper;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.InferenceType;

import oquare.owlapi.metrics.basic.AggregatedOfAssertedDirectSuperClasses;
import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSubClasses;
import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSuperClasses;
import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSuperClassesOfLeafClasses;
import oquare.owlapi.metrics.basic.AssertedMaxDepthOfOntologyClasses;
import oquare.owlapi.metrics.basic.AssertedMultipleParentClassesInSignature;
import oquare.owlapi.metrics.basic.ClassesInSignature;
import oquare.owlapi.metrics.basic.DefinedClassesInSignature;
import oquare.owlapi.metrics.basic.DisjointClassesInSignature;
import oquare.owlapi.metrics.basic.InferredClassesInTheDomainOfProperties;
import oquare.owlapi.metrics.basic.InferredDirectSubClassesOfThing;
import oquare.owlapi.metrics.basic.InferredLeafClassesInSignature;
import oquare.owlapi.metrics.basic.InferredMaxDepthOfOntologyClasses;
import oquare.owlapi.metrics.basic.InferredMultipleParentClassesInSignature;
import oquare.owlapi.metrics.basic.InferredPathsFromLeavesToThing;
import oquare.owlapi.metrics.basic.InstancesInSignature;
import oquare.owlapi.metrics.basic.LabelsAndCommentsInSignature;
import oquare.owlapi.metrics.basic.PropertiesInSignature;
import oquare.owlapi.metrics.basic.UsageOfPropertiesInSignature;
import oquare.owlapi.metrics.performance.PerformanceMetrics;
import um.owlapi.utils.MultiMap;
import um.owlapi.utils.OWLUtils;
import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.relationships.expanders.OwlClassExpander_InferredSubclasses;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class OquareBasicMetrics_OwlApi implements OquareBasicMetrics {
	
	private PerformanceMetrics performance = null;
	
	private Neo4jGraphedOntology graph = null;
	
	private ClassesInSignature cis = null;
	private InferredLeafClassesInSignature lcis = null;
	public AssertedMaxDepthOfOntologyClasses amd = null;
	private AggregatedOfInferredDirectSuperClassesOfLeafClasses aoidscolc = null;
	private AggregatedOfInferredDirectSuperClasses aoidsuperc = null;
	private AggregatedOfAssertedDirectSuperClasses aoadsuperc = null;
	private InferredPathsFromLeavesToThing pfl2t = null;
	private InferredMultipleParentClassesInSignature impc = null;
	private AssertedMultipleParentClassesInSignature ampc = null;
	private InstancesInSignature iis = null; 
	private UsageOfPropertiesInSignature uop = null;
	private AggregatedOfInferredDirectSubClasses aoidsubc = null;
	private InferredDirectSubClassesOfThing idscot = null;
	private LabelsAndCommentsInSignature lacis = null;
	private InferredClassesInTheDomainOfProperties icitdop = null;
	public InferredMaxDepthOfOntologyClasses md = null;
	private DefinedClassesInSignature defCS = null;
	private DisjointClassesInSignature dsjCS = null;
	
	public OquareBasicMetrics_OwlApi(String ontology, ReasonerType reasonerType,
			List<String> inferenceTypes)
					throws ReasonerException, OWLOntologyCreationException {
		
		long oquareMetricsInitialTime = System.currentTimeMillis();

		// Create the object with the performance
		this.performance = new PerformanceMetrics();

		// Load the ontology with OWLApi ignoring missing imports
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		//OWLOntologyLoaderConfiguration ontologyLoaderConfiguration = new OWLOntologyLoaderConfiguration().setMissingImportHandlingStrategy(MissingImportHandlingStrategy.SILENT);
		OWLOntologyIRIMapper iriMapper = OWLUtils.getIRIMapper(ontology);
		if (iriMapper != null) {
			manager.getIRIMappers().add(iriMapper);
		}
		manager.getOntologyConfigurator().setMissingImportHandlingStrategy(MissingImportHandlingStrategy.SILENT);
		OWLOntologyDocumentSource ontologyDocumentSource;
		OWLOntology o;
		if ( UrlValidator.getInstance().isValid(ontology) ) {
			 // o = manager.loadOntologyFromOntologyDocument(IRI.create(ontology));
			 ontologyDocumentSource = new IRIDocumentSource(IRI.create(ontology));
			 o = manager.loadOntologyFromOntologyDocument(ontologyDocumentSource);
		}
		else if ( (new File(ontology)).exists() ) {
			// o = manager.loadOntologyFromOntologyDocument(new File(ontology));
			ontologyDocumentSource = new FileDocumentSource(new File(ontology));
			o = manager.loadOntologyFromOntologyDocument(ontologyDocumentSource);
		}
		else {
			throw new IllegalStateException("The ontology file format could not been recognised.");
		}
	
		// Create the reasoner
		long iReasoningTime, fReasoningTime;
		iReasoningTime = System.currentTimeMillis();

		// Create the inference type list
		List<InferenceType> tipos = new ArrayList<InferenceType>();
		for ( String inference : inferenceTypes ) {
			if ( inference.trim().toUpperCase().compareTo("CLASS_ASSERTIONS") == 0 ) {
				tipos.add(InferenceType.CLASS_ASSERTIONS);
			}
			else if ( inference.trim().toUpperCase().compareTo("CLASS_HIERARCHY") == 0 ) {
				tipos.add(InferenceType.CLASS_HIERARCHY);
			}
			else if ( inference.trim().toUpperCase().compareTo("DATA_PROPERTY_ASSERTIONS") == 0 ) {
				tipos.add(InferenceType.DATA_PROPERTY_ASSERTIONS);
			}
			else if ( inference.trim().toUpperCase().compareTo("DATA_PROPERTY_HIERARCHY") == 0 ) {
				tipos.add(InferenceType.DATA_PROPERTY_HIERARCHY);
			}
			else if ( inference.trim().toUpperCase().compareTo("DIFFERENT_INDIVIDUALS") == 0 ) {
				tipos.add(InferenceType.DIFFERENT_INDIVIDUALS);
			}
			else if ( inference.trim().toUpperCase().compareTo("DISJOINT_CLASSES") == 0 ) {
				tipos.add(InferenceType.DISJOINT_CLASSES);
			}
			else if ( inference.trim().toUpperCase().compareTo("OBJECT_PROPERTY_ASSERTIONS") == 0 ) {
				tipos.add(InferenceType.OBJECT_PROPERTY_ASSERTIONS);
			}
			else if ( inference.trim().toUpperCase().compareTo("OBJECT_PROPERTY_HIERARCHY") == 0 ) {
				tipos.add(InferenceType.OBJECT_PROPERTY_HIERARCHY);
			}
			else if ( inference.trim().toUpperCase().compareTo("SAME_INDIVIDUAL") == 0 ) {
				tipos.add(InferenceType.SAME_INDIVIDUAL);
			}
		}
		InferenceType[] parametro = new InferenceType[tipos.size()];
		System.out.println("Inferece options:");
		for ( int i = 0; i < tipos.size(); i++ ) {
			parametro[i] = tipos.get(i);
			System.out.println(tipos.get(i));
		}
		
		MyReasoner orf = MyReasonerFactory.createDefaultReasoner(reasonerType, o, parametro);
		fReasoningTime = System.currentTimeMillis();
		performance.setClassificationTime(fReasoningTime-iReasoningTime);
				
		// Create the expander
		OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(orf.getReasoner());
				
		// Calculate the number of classes in the signature
		cis = new ClassesInSignature(o);
		performance.setClassesInSignature(cis.getOcs().size());

		// Calculate the leaf classes
		lcis = new InferredLeafClassesInSignature(o, orf.getReasoner());
		performance.setLeafClassesInSignature(lcis.getLcs().size());

		// Calculate tha asserted max path
		amd = new AssertedMaxDepthOfOntologyClasses(o, lcis.getLcs()); // FIXME Ojo, porque el conjunto de hojas es el inferido.
		
		// Calculate the aggregation of direct ancestor from leaf classes
		aoidscolc = new AggregatedOfInferredDirectSuperClassesOfLeafClasses(o, orf.getReasoner());

		// Calculate the aggregation of direct ancestor 
		aoidsuperc = new AggregatedOfInferredDirectSuperClasses(o, orf.getReasoner());

		// Calculate the aggregation of direct ancestor 
		aoadsuperc = new AggregatedOfAssertedDirectSuperClasses(o);

		// Build the graph
		long iNeo4jCreationTime, fNeo4jCreationTime;
		iNeo4jCreationTime = System.currentTimeMillis();
		graph = new Neo4jGraphedOntology(o, inferredModelExpander);
		fNeo4jCreationTime = System.currentTimeMillis();
		performance.setNeo4GraphBuiltTime(fNeo4jCreationTime-iNeo4jCreationTime);
		
		// Heuristic for set the max length of paths (double of asserted max path)
		int maxDepth = amd.getDeepestPath().size()*2;
		
		// Calculate paths from laves to thing
		long iPathSearchTime, fPathSearchTime;
		iPathSearchTime = System.currentTimeMillis();
		pfl2t = new InferredPathsFromLeavesToThing(graph.getFactory(), o, lcis.getLcs(), maxDepth);
		fPathSearchTime = System.currentTimeMillis();
		performance.setPathSearchTime(fPathSearchTime-iPathSearchTime);

		// Calculate the max. depth
		md = new InferredMaxDepthOfOntologyClasses(graph, pfl2t);
		
		// Calculate the number of multi-parent classes in the inferred model
		impc = new InferredMultipleParentClassesInSignature(o, orf.getReasoner());

		// Calculate the number of multi-parent classes in the asserted model
		ampc = new AssertedMultipleParentClassesInSignature(o);

		// Calculate the number of individuals
		iis = new InstancesInSignature(o);

		// Obtain the properties in the ontology 
		PropertiesInSignature pis = new PropertiesInSignature(o);
		
		// Calculate the usage of object and data properties
		uop = new UsageOfPropertiesInSignature(o, pis);
		
		// Calculate the attributes
		icitdop = new InferredClassesInTheDomainOfProperties(o, orf.getReasoner(), pis);

		// Calculate the number of subClassOf relationships
		aoidsubc = new AggregatedOfInferredDirectSubClasses(o, orf.getReasoner());

		// Calculate the descendant of thing
		idscot = new InferredDirectSubClassesOfThing(o, orf.getReasoner());
				
		// Calculate annotations
		lacis = new LabelsAndCommentsInSignature(o, cis);
		
		// Calculate defined classes
		defCS = new DefinedClassesInSignature(o, orf, cis);
		
		// Calculate disjoint classes
		dsjCS = new DisjointClassesInSignature(o);
		
		// Store memory performance
		System.runFinalization();
		System.gc();
		double freeMemPerct = (Double.valueOf(Runtime.getRuntime().freeMemory())/Double.valueOf(Runtime.getRuntime().maxMemory()))*100.;
		performance.setPerctOfFreeMemAtTheEnd(freeMemPerct);
	
		// Register the execution time
		long oquareMetricsFinalTime = System.currentTimeMillis();
		performance.setOquareExecutionTime(oquareMetricsFinalTime-oquareMetricsInitialTime);
		
		// Close Neo4j database
		graph.shutdownFactoryDB();
		
	}
	
	@Override
	public int getNumeroClases() {
		return cis.getOcs().size();
	}
	
	public String getNumeroClasesStr() {
		int counter = 1;
		String result = "";
		result += "Metric value: "+getNumeroClases();
		result += "\n\n";		
		for ( OWLClass currentClass : cis.getOcs() ) {
			result += "Class "+counter+": "+"\t";
			result += currentClass.getIRI().toURI();
			result += "\n";
			counter++;
		}
		return result;
	}

	@Override
	public int getNumeroClasesHoja() {
		return this.lcis.getLcs().size();
	}
	
	public String getNumeroClasesHojaStr() {
		int counter = 1;
		String result = "";
		result += "Metric value: "+getNumeroClasesHoja();
		result += "\n\n";		
		for ( OWLClass currentClass : lcis.getLcs() ) {
			result += "Leaf Class "+counter+": "+"\t";
			result += currentClass.getIRI().toURI();
			result += "\n";
			counter++;
		}
		return result;
	}
	
	@Override
	public int getNumeroDeUsosPropiedades() {
		return uop.getDataPropertyUsage()+uop.getObjectPropertyUsage();
	}
	
	public String getNumeroDeUsosPropiedadesStr() {
		String result = "";
		result += "Metric value: "+getNumeroDeUsosPropiedades();
		result += "\n\n";
		//int counter = 1;
		result += "Data properties usage:";
		result += "\n";
		for ( OWLDataProperty key : uop.getDpum().keySet() ) {
			result += "\t"+key+": "+uop.getDpum().get(key).size()+" usages";
			result += "\n";
			//for ( OWLAxiom v : uop.getMapDataPropertyUsage().get(key) ) {
			//	result += "\t"+"\t"+" - "+v;
			//	result += "\n";
			//}
		}
		result += "Object properties usage:";
		result += "\n";
		for ( OWLObjectProperty key : uop.getOpum().keySet() ) {
			result += "\t"+key+": "+uop.getOpum().get(key).size()+" usages";
			result += "\n";
			//for ( OWLAxiom v : uop.getMapObjectPropertyUsage().get(key) ) {
			//	result += "\t"+"\t"+" - "+v;
			//	result += "\n";
			//}
		}
		return result;
	}

	@Override
	public int getSumaPadresDirectosClasesHoja() {
		int value = 0;
		for ( OWLClass key : aoidscolc.getMpc().keySet() ) {
			value += aoidscolc.getMpc().get(key).size();
		}
		return value;
	}
	
	public String getSumaPadresDirectosClasesHojaStr() {
		String result = "";
		result += "Metric value: "+getSumaPadresDirectosClasesHoja();
		result += "\n\n";
		int counter = 1;
		for ( OWLClass key : aoidscolc.getMpc().keySet() ) {
			result += "Clase hoja: "+key;
			result += "\n";
			for ( OWLClass currentDirectAncestor : aoidscolc.getMpc().get(key) ) {
				result += "\tPadre directo "+counter+": "+currentDirectAncestor;
				result += "\n";	
				counter++;
			}
		}
		return result;
	}

	@Override
	public int getSumaPadresDirectosClases(Boolean inInferredModel) {
		MultiMap<OWLClass, OWLClass> mpc;
		if ( inInferredModel ) {
			mpc = aoidsuperc.getMpc();
		}
		else {
			mpc = aoadsuperc.getDsuperpcm();
		}
		int value = 0;
		for ( OWLClass key : mpc.keySet() ) {
			value += mpc.get(key).size();
		}
		return value;
		
	}

	public String getSumaPadresDirectosClasesStr(Boolean inInferredModel) {
		String result = "";
		result += "Metric value (InInferredModel="+inInferredModel+"): "+getSumaPadresDirectosClases(inInferredModel);
		result += "\n\n";
		
		MultiMap<OWLClass, OWLClass> mpc;
		if ( inInferredModel ) {
			mpc = aoidsuperc.getMpc();
		}
		else {
			mpc = aoadsuperc.getDsuperpcm();
		}
		
		int counter = 1;
		for ( OWLClass key : mpc.keySet() ) {
			result += "Clase hija: "+key;
			result += "\n";
			for ( OWLClass currentDirectAncestor : mpc.get(key) ) {
				result += "\tPadre directo "+counter+": "+currentDirectAncestor;
				result += "\n";	
				counter++;
			}
		}
		return result;
	}
	
	@Override
	public int getSumaLongitudCaminosHojaHastaThing() {
		return pfl2t.getAggregatedOfPathLength();
	}
	
	public String getSumaLongitudCaminosHojaHastaThingStr() {
		try (Transaction tx = graph.getFactory().getGraphDb().beginTx()) {
			String result = "";
			result += "Metric value: "+getSumaLongitudCaminosHojaHastaThing();
			result += "\n\n";
			if ( pfl2t.getMapPathsFromLeaf2Thing() != null ) {
				for ( OWLClass currentClass : pfl2t.getMapPathsFromLeaf2Thing().keySet() ) {
					result += "Nodo hoja: "+currentClass;
					result += "\n";
					for ( Path currentPath : pfl2t.getMapPathsFromLeaf2Thing().get(currentClass) ) {
						result += "\t"+"Length: "+currentPath.length();
						result += "\n";
						for ( Node n : currentPath.nodes() ) {
							result += "\t"+"\t"+graph.getFactory().getMapNodeIri().get(n);
							result += "\n";
						}
					}
				}
			}
			else {
				result = "The number of leaves is greater than "+InferredPathsFromLeavesToThing.MAX_LEAVES_TO_STORE_PATH_INFORMATION+" so no information about the paths is stored.";
			}
			return result;
		}
		catch ( Exception ex ) {
			ex.printStackTrace();
			throw ex;
		}
	}

	@Override
	public int getNumeroCaminosTotales() {
		return pfl2t.getNumberOfPaths();
	}
	
	public String getNumeroCaminosTotalesStr() {
		try (Transaction tx = graph.getFactory().getGraphDb().beginTx()) {
			int counter = 1;
			String result = "";
			result += "Metric value: "+getNumeroCaminosTotales();
			result += "\n\n";
			if ( pfl2t.getMapPathsFromLeaf2Thing() != null ) {
				for ( OWLClass currentClass : pfl2t.getMapPathsFromLeaf2Thing().keySet() ) {
					result += "Leaf class: "+currentClass;
					result += "\n";
					for ( Path currentPath : pfl2t.getMapPathsFromLeaf2Thing().get(currentClass) ) {
						result += "\t"+"Path "+counter;
						result += "\n";	
						for ( Node n : currentPath.nodes() ) {
							result += "\t"+"\t"+graph.getFactory().getMapNodeIri().get(n);
							result += "\n";	
						}
						counter++;
					}
				}
			}
			else {
				result = "The number of leaves is greater than "+InferredPathsFromLeavesToThing.MAX_LEAVES_TO_STORE_PATH_INFORMATION+" so no information about the paths is stored.";
			}
			return result;
		}
		catch ( Exception ex ) {
			throw ex;
		}
	}

	@Override
	public int getNumeroClasesMasDeUnPadreDirecto(Boolean inInferredModel) {
		if ( inInferredModel ) {
			return this.impc.getImpc().keySet().size();
		}
		else {
			return this.ampc.getAmpc().keySet().size();
		}
	}
	
	public String getNumeroClasesMasDeUnPadreDirectoStr(Boolean inInferredModel) {
		String result = "";
		result += "Metric value (InInferredModel="+inInferredModel+"): "+getNumeroClasesMasDeUnPadreDirecto(inInferredModel);
		result += "\n\n";
		int counter = 1;
		
		MultiMap<OWLClass, OWLClass> mpc = null;
		if ( inInferredModel ) {
			mpc = impc.getImpc();
		}
		else {
			mpc = ampc.getAmpc();
		}
		
		for ( OWLClass key : mpc.keySet() ) {
			result += "Clase hijo "+counter+":";
			result += "\n";
			result += key;
			result += "\n";
			result += "\t"+"Clases padres: "+key;
			result += "\n";	
			for ( OWLClass currentDirectAncestor : mpc.get(key) ) {
				result += "\t"+currentDirectAncestor;
				result += "\n";	
			}
			counter++;
		}
		return result;
	}

	@Override
	public int getNumeroTotalDeInstancias() {
		return iis.getIcs().size();
	}
	
	public String getNumeroTotalDeInstanciasStr() {
		String result = "";
		result += "Metric value: "+getNumeroTotalDeInstancias();
		result += "\n\n";
		int counter = 1;
		for ( OWLIndividual currentIndividual : iis.getIcs() ) {
			result += "Instancia "+counter+": ";
			result += currentIndividual;
			result += "\n";
			counter++;
		}
		return result;
	}

	@Override
	public int getSumaRelacionesClase() {
		int value = 0;
		for ( OWLClass key : aoidsubc.getIsubcm().keySet() ) {
			value += aoidsubc.getIsubcm().get(key).size();
		}
		return value;
	}
	
	public String getSumaRelacionesClaseStr() {
		String result = "";
		result += "Metric value: "+getSumaRelacionesClase();
		result += "\n\n";
		int counter = 1;
		for ( OWLClass key : aoidsubc.getIsubcm().keySet() ) {
			result += key;
			result += "\n";
			for ( OWLClass currentDirectAncestor : aoidsubc.getIsubcm().get(key) ) {
				result += "\tRel. clase "+counter+": "+currentDirectAncestor;
				result += "\n";	
				counter++;
			}
		}
		return result;
	}

	@Override
	public int getSumaRelacionesThing() {
		return idscot.getIsot().size();
	}
	
	public String getSumaRelacionesThingStr() {
		String result = "";
		for ( OWLClass currentDescendant : idscot.getIsot() ) {
			result += currentDescendant;
			result += "\n";			
		}
		return result;
	}

	@Override
	public int getSumaAnotaciones() {
		return lacis.getLs().size()+lacis.getCs().size();
	}
	
	public String getSumaAnotacionesStr() {
		String result = "";
		result += "Metric value: "+getSumaAnotaciones();
		result += "\n\n";
		result += "Labels:";
		result += "\n";
		for ( OWLAnnotation currentLabel : lacis.getLs() ) {
			result += "\t"+currentLabel;
			result += "\n";
		}
		result += "Comments:";
		result += "\n";
		for ( OWLAnnotation currentComment : lacis.getCs() ) {
			result += "\t"+currentComment;
			result += "\n";
		}
		return result;
	}

	@Override
	public int getSumaAtributos() {
		int atts = 0;
		for ( @SuppressWarnings("rawtypes") OWLProperty currentProp : icitdop.getPropDom().keySet() ) {
			atts += icitdop.getPropDom().get(currentProp).size();
		}
		return atts;
	}
	
	public String getSumaAtributosStr() {
		String result = "Metric value: "+getSumaAtributos();
		result += "\n\n";
		result += "Attributes in signagure:";
		result += "\n";
		int count = 1;
		for ( @SuppressWarnings("rawtypes") OWLProperty currentProp : icitdop.getPropDom().keySet() ) {
			result += "\t"+currentProp;
			result += "\n";
			for ( OWLClass currentClass : icitdop.getPropDom().get(currentProp)) {
				result += "Att. number "+count+" in class "+currentClass;
				result += "\n";
				count++;
			}
		}
		return result;
	}
	
	@Override
	public int getProfundidadMaxima(Boolean inInferredModel) {
		if ( inInferredModel ) {
			return md.getDeepestPath().size();	
		}
		else {
			return amd.getDeepestPath().size();
		}
	}
	
	public String getProfundidadMaximaStr(Boolean inInferredModel) {
		String result = "";
		result += "Metric value (inInferredModel="+inInferredModel+"): "+getProfundidadMaxima(inInferredModel);
		result += "\n\n";
		result += "Camino con profundidad máxima: "+"\n"+"\n";
		for ( OWLClass currentClass : md.getDeepestPath() ) {
			result += currentClass;
			result += "\n";	
		}
		return result;
	}
	
	// PERFORMANCE METRICS
	
	public PerformanceMetrics getPerformance() {
		return performance;
	}

	@Override
	public int getNumeroClasesDefinidas() {
		return defCS.getDefcs().size();
	}
	
	public String getNumeroClasesDefinidasStr() {
		int counter = 1;
		String result = "";
		result += "Metric value: "+getNumeroClasesDefinidas();
		result += "\n\n";		
		for ( OWLClass currentClass : defCS.getDefcs() ) {
			result += "Class "+counter+": "+"\t";
			result += currentClass.getIRI().toURI();
			result += "\n";
			counter++;
		}
		return result;
	}

	@Override
	public int getNumeroClasesDisjuntas() {
		return dsjCS.getDijcs().size();
	}
	
	public String getNumeroClasesDisjuntasStr() {
		int counter = 1;
		String result = "";
		result += "Metric value: "+getNumeroClasesDisjuntas();
		result += "\n\n";		
		for ( OWLClass currentClass : dsjCS.getDijcs() ) {
			result += "Class "+counter+": "+"\t";
			result += currentClass.getIRI().toURI();
			result += "\n";
			counter++;
		}
		return result;
	}

	@Override
	public int getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(
			Boolean inInferredModel) {
		// Obtain the set of multiparent classes
		MultiMap<OWLClass, OWLClass> mpc = null;
		if ( inInferredModel ) {
			mpc = impc.getImpc();
		}
		else {
			mpc = ampc.getAmpc();
		}
		// Calculate the number of parent of multiparent classes
		int count = 0;
		for ( OWLClass multiParent : mpc.keySet() ) {
			count += mpc.get(multiParent).size();
		}
		return count;
	}
	
	public String getSumaPadresDirectosDeClasesConMasDeUnPadreDirectoStr(
			Boolean inInferredModel) {
		String result = "";
		result += "Metric value (inInferredModel="+inInferredModel+"): "+getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(inInferredModel);
		result += "\n\n";
		result += "Padres directos de clases con más de un padre directo: "+"\n"+"\n";
		// Obtain the set of multiparent classes
		MultiMap<OWLClass, OWLClass> mpc = null;
		if ( inInferredModel ) {
			mpc = impc.getImpc();
		}
		else {
			mpc = ampc.getAmpc();
		}
		// Calculate the number of parent of multiparent classes
		int count = 1;
		for ( OWLClass multiParent : mpc.keySet() ) {
			result += "\tClass with more than one direct parent: "+multiParent;
			result += "\n";
			for ( OWLClass parent : mpc.get(multiParent)) {
				result += "\t\tParent Número "+count+": "+parent;
				result += "\n";
				count++;	
			}
		}
		return result;
	}

	@Override
	public int getNumberOfCycles(Boolean inInferredModel) {
		// Obtain the set cycles
		List<List<OWLClass>> listaCyclos = null;
		if ( ! inInferredModel ) {
			listaCyclos = amd.getCycles();
		}
		// return -1 if inferred and the number of cycles if asserted
		if ( listaCyclos == null ) {
			return -1;
		}
		else{
			return listaCyclos.size();
		}
	}
	
	public String getNumberOfCyclesStr(
			Boolean inInferredModel) {
		String result = "";
		result += "Metric value (inInferredModel="+inInferredModel+"): "+getNumberOfCycles(inInferredModel);
		result += "\n\n";
		result += "Ciclos encontrados: "+"\n"+"\n";
		// Obtain the set of multiparent classes
		int count = 1;
		if ( ! inInferredModel ) {
			for ( List<OWLClass> cicloActual : amd.getCycles() ) {
				result += "\tCiclo número: "+count+"\n";
				for ( OWLClass classDelCiclo : cicloActual ) {
					result += "\t\t";
					result += classDelCiclo;
					result += "\n";
				}
				count++;		
			}
		}
		return result;
	}

}
