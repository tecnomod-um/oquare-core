package um.owlapi2neo4jgraph.relationships.expanders;

import static org.junit.Assert.assertTrue;

import java.util.logging.Logger;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.Node;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.Test_Neo4jGraphedOntology;
import um.owlapiextension.reasoning.MyHermitReasoner;

public class Test_OwlOntology2Neo4jGraph_InferredSubclasses {

	private static final int EXPECTED_NUMBER_OF_NODES = 101;
	private static final int EXPECTED_NUMBER_OF_RELATIONSHPS = 250;
	
	@Test
	public void test() throws Exception {
		
		// Obtain the pizza ontology
		OWLOntology pizzaOntology = Test_Neo4jGraphedOntology.getPizzaOntology();
		
		// Reason the ontology 
		OWLReasoner reasoner = createReasoner(pizzaOntology);
		
		// Create the expander for building the inferred model
		OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(reasoner);
		
		// Create a OwlApi2Neo4jReasoner
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(pizzaOntology, inferredModelExpander);
		assertTrue(graph.getFactory().getNumberOfNodes() == EXPECTED_NUMBER_OF_NODES);
		assertTrue(graph.getFactory().getNumberOfRelationships() == EXPECTED_NUMBER_OF_RELATIONSHPS);
		
	}

	public static OWLReasoner createReasoner (OWLOntology ontology) throws Exception {
		// Create the reasoner
		Logger.getAnonymousLogger().info("Running Hermit reasoner");
						
		// Create Snorocket classifier		
		MyHermitReasoner reasoner = new MyHermitReasoner(ontology, InferenceType.CLASS_HIERARCHY, InferenceType.DISJOINT_CLASSES);
				
		// Classify
		Logger.getAnonymousLogger().info("Classifying");
		Logger.getAnonymousLogger().info("InferenceType="+InferenceType.CLASS_HIERARCHY+", "+InferenceType.DISJOINT_CLASSES);
		long initTime = System.currentTimeMillis();
		reasoner.getReasoner().precomputeInferences(
			InferenceType.CLASS_ASSERTIONS,
			InferenceType.CLASS_HIERARCHY,
			InferenceType.DATA_PROPERTY_ASSERTIONS,
			InferenceType.DATA_PROPERTY_HIERARCHY,
			InferenceType.DIFFERENT_INDIVIDUALS,
			InferenceType.DISJOINT_CLASSES,
			InferenceType.OBJECT_PROPERTY_ASSERTIONS,
			InferenceType.OBJECT_PROPERTY_HIERARCHY,
			InferenceType.SAME_INDIVIDUAL);
				
		// Check inconsistency
		Node<OWLClass> inconsistentClasses = reasoner.getReasoner().getUnsatisfiableClasses();
		if ( inconsistentClasses.getSize() > 1 ) {
			Logger.getAnonymousLogger().severe("The ontology has unsatisfiable classes so we stop the Oquare metrics calculation");
			for ( OWLClass unsatisfiableClasses : inconsistentClasses.getEntities()) {
				Logger.getAnonymousLogger().severe("\t"+unsatisfiableClasses);
			}
			System.exit(-1);
		}
				
		// Save the reasoning time
		long reasoningTime = System.currentTimeMillis() - initTime;
		Logger.getAnonymousLogger().info("Classifying time in "+reasoningTime+" msec");
	
		return reasoner.getReasoner();
		
	}
	
}
