package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;

import java.util.List;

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

public class Test_AssertedMaxDepthOfOntologyFromClassesInSignature {

	public static final int EXPECTED_MAX_DEPTH_PIZZA = 7;
	public static final int EXPECTED_MAX_DEPTH_DENDITRIC = 3;
	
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
		
		// Obtain the inferred leaves
		InferredLeafClassesInSignature ilcis = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
		
		// Obtain the deeper path
		AssertedMaxDepthOfOntologyClasses amdooc;
		amdooc = new AssertedMaxDepthOfOntologyClasses(ontology, ilcis.getLcs());
	
		// Print the deeper path
		System.out.println("Deepest asserted path length: "+amdooc.getDeepestPath().size());
		printPath(amdooc.getDeepestPath());
		
		// Check the result
		assertTrue(amdooc.getDeepestPath().size() == EXPECTED_MAX_DEPTH_PIZZA);
		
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
		
		// Obtain the inferred leaves
		InferredLeafClassesInSignature ilcis = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
				
		// Obtain the deeper path
		AssertedMaxDepthOfOntologyClasses amdooc;
		amdooc = new AssertedMaxDepthOfOntologyClasses(ontology, ilcis.getLcs());
			
		// Print the deeper path
		System.out.println("Deepest asserted path length: "+amdooc.getDeepestPath().size());
		printPath(amdooc.getDeepestPath());
				
		// Check the result
		assertTrue(amdooc.getDeepestPath().size() == EXPECTED_MAX_DEPTH_DENDITRIC);
		
	}
	
	public static void printPath (List<OWLClass> path) {
		for ( OWLClass currentClass : path ) {
			System.out.println("- "+currentClass);
		}
	}
	
}
