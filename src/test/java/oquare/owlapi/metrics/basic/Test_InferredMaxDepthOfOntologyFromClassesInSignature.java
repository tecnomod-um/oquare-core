package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;

import java.util.LinkedList;

import oquare.owlapi.Test_LoadDefaultTestOntologies;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.relationships.expanders.OwlClassExpander_InferredSubclasses;

public class Test_InferredMaxDepthOfOntologyFromClassesInSignature {

	public static final int EXPECTED_MAX_DEPTH_PIZZA = 9;
	public static final int EXPECTED_MAX_DEPTH_DENDITRIC = 7;
	
	@Test
	public void test_Pizza() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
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

		// Creamos el grafo para buscar los caminos
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(ontology, new OwlClassExpander_InferredSubclasses(osr.getReasoner())); 
		
		// Obtain the inferred leaves
		InferredLeafClassesInSignature ilcis = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
		
		// Obtain all the paths in the ontology
		InferredPathsFromLeavesToThing ipfltt;
		ipfltt = new InferredPathsFromLeavesToThing(graph.getFactory(), ontology, ilcis.getLcs(), EXPECTED_MAX_DEPTH_PIZZA+1);
		
		// Obtain the deeper path
		InferredMaxDepthOfOntologyClasses deepestPath = new InferredMaxDepthOfOntologyClasses(graph, ipfltt);
        
		// Print the deeper path
		System.out.println("Inferred deepest path length: "+deepestPath.getDeepestPath().size());
		printPath(deepestPath.getDeepestPath());
		
		// Check the result
		assertTrue(deepestPath.getDeepestPath().size() == EXPECTED_MAX_DEPTH_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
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
		
		// Creamos el grafo para buscar los caminos
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(ontology, new OwlClassExpander_InferredSubclasses(osr.getReasoner())); 
				
		// Obtain the inferred leaves
		InferredLeafClassesInSignature ilcis = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
				
		// Obtain all the paths in the ontology
		InferredPathsFromLeavesToThing ipfltt;
		ipfltt = new InferredPathsFromLeavesToThing(graph.getFactory(), ontology, ilcis.getLcs(), EXPECTED_MAX_DEPTH_DENDITRIC+1);
		
		// Obtain the deeper path
		InferredMaxDepthOfOntologyClasses deepestPath = new InferredMaxDepthOfOntologyClasses(graph, ipfltt);
        
		// Print the deeper path
		System.out.println("Inferred deepest path length: "+deepestPath.getDeepestPath().size());
		printPath(deepestPath.getDeepestPath());
		
		// Check the result
		assertTrue(deepestPath.getDeepestPath().size() == EXPECTED_MAX_DEPTH_DENDITRIC);
		
	}
	
	public static void printPath (LinkedList<OWLClass> path) {
		for ( OWLClass currentClass : path ) {
			System.out.println("\t- "+currentClass);
		}
	}
	
}
