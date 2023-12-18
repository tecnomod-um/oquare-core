package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.neo4j.graphdb.Transaction;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.relationships.expanders.OwlClassExpander_InferredSubclasses;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class Test_InferredAscendingPathsBetweenTwoClasses {

	private static final Integer MAX_DEPTH = 1000;
	
	public static final String LEAF_NODE_URI_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Mushroom";
	public static final int EXPECTED_PATHS_FROM_PIZZA_LEAF_NODE = 4;
	public static final String LEAF_NODE_URI_DENDITRIC = "http://purl.obolibrary.org/obo/DC_CL_0000107";
	public static final int EXPECTED_PATHS_FROM_DENDITRIC_LEAF_NODE = 1;
	
	@Test
	public void test_Pizza() throws Exception {
		
		// Obtain the graph from pizza ontology
		Neo4jGraphedOntology pizzaOntologyGraph = getPizzaNeo4jGraph();
		
		// Obtain classes: a random leaf class and Thing
		OWLClass thing = pizzaOntologyGraph.getOntology().getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		OWLClass leafClass = pizzaOntologyGraph.getOntology().getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(LEAF_NODE_URI_PIZZA));
	
		// Obtain nodes
		Node leafClassNode = pizzaOntologyGraph.getFactory().getNode(leafClass);
		Node thingClassNode = pizzaOntologyGraph.getFactory().getNode(thing);
			
		// Obtain the paths
		InferredAscendingPathsBetweenTwoClasses paths;
		paths = new InferredAscendingPathsBetweenTwoClasses(pizzaOntologyGraph.getFactory(), leafClassNode, thingClassNode, MAX_DEPTH);
		
		System.out.println("Number of paths found: "+paths.getPaths().size());
		int counter = 1;
		for ( Path currentPath : paths.getPaths() ) {
			Transaction tx = null;
			try {
				tx = pizzaOntologyGraph.getFactory().getGraphDb().beginTx();
				System.out.println("Path "+counter+":");
				System.out.println("\t"+currentPath);
			}
			finally {
				if ( tx != null ) {
					tx.close();
				}
				counter++;
			}
		}
			
		// Print nodes equivalency
		assertTrue(paths.getPaths().size() == EXPECTED_PATHS_FROM_PIZZA_LEAF_NODE);
		
	}
	
	@Test
	public void test_Denditric() throws Exception {
		
		// Obtain the graph from pizza ontology
		Neo4jGraphedOntology dendriticOntologyGraph = getDenditricNeo4jGraph();
	
		// Obtain classes: a random leaf class and Thing
		OWLClass thing = dendriticOntologyGraph.getOntology().getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		OWLClass leafClass = dendriticOntologyGraph.getOntology().getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(LEAF_NODE_URI_DENDITRIC));
			
		// Obtain nodes
		Node leafClassNode = dendriticOntologyGraph.getFactory().getNode(leafClass);
		Node thingClassNode = dendriticOntologyGraph.getFactory().getNode(thing);
		
		// Print the paths
		// Obtain the paths
		InferredAscendingPathsBetweenTwoClasses paths;
		paths = new InferredAscendingPathsBetweenTwoClasses(dendriticOntologyGraph.getFactory(), leafClassNode, thingClassNode, MAX_DEPTH);
			
		System.out.println("Number of paths found: "+paths.getPaths().size());
		int counter = 1;
		for ( Path currentPath : paths.getPaths() ) {
			Transaction tx = null;
			try {
				tx = dendriticOntologyGraph.getFactory().getGraphDb().beginTx();
				System.out.println("Path "+counter+":");
				System.out.println("\t"+currentPath);
			}
			finally {
				if ( tx != null ) {
					tx.close();
				}
				counter++;
			}
		}
			
		// Print nodes equivalency
		assertTrue(paths.getPaths().size() == EXPECTED_PATHS_FROM_DENDITRIC_LEAF_NODE);
		
	}
	
	public static Neo4jGraphedOntology getPizzaNeo4jGraph() throws ReasonerException, OWLOntologyCreationException {
		
		// Build the graph
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the expander
		OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(osr.getReasoner());
		
		// Build the graph
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(ontology, inferredModelExpander);
		return graph;
		
	}
	
	public static Neo4jGraphedOntology getDenditricNeo4jGraph() throws ReasonerException, OWLOntologyCreationException {
		
		// Build the graph
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the expander
		OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(osr.getReasoner());
		
		// Build the graph
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(ontology, inferredModelExpander);
		return graph;
		
	}
	
}
