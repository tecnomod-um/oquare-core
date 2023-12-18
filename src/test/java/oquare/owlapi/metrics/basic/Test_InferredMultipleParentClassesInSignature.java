package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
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
import org.semanticweb.owlapi.util.MultiMap;

public class Test_InferredMultipleParentClassesInSignature {

	public static final int EXPECTED_MULTIPLE_PARENT_CLASSES_PIZZA = 29;
	public static final int EXPECTED_MULTIPLE_PARENT_CLASSES_DENDITRIC = 1;
	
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
		
		// Obtain the leaf classes
		InferredMultipleParentClassesInSignature mpc = new InferredMultipleParentClassesInSignature(ontology, osr.getReasoner());
        
		// Print the result
		System.out.println("Inferred multiple parent classes: "+mpc.getImpc().keySet().size());
		printMultipleParentClassesInSignature(mpc.getImpc());
		
		// Check the result
		assertTrue(mpc.getImpc().keySet().size() == EXPECTED_MULTIPLE_PARENT_CLASSES_PIZZA);
		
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
		
		// Obtain the leaf classes
		InferredMultipleParentClassesInSignature mpc = new InferredMultipleParentClassesInSignature(ontology, osr.getReasoner());
        
		// Print the result
		System.out.println("Number of inferred multiple parent classes: "+mpc.getImpc().keySet().size());
		printMultipleParentClassesInSignature(mpc.getImpc());
		
		// Check the result
		assertTrue(mpc.getImpc().keySet().size() == EXPECTED_MULTIPLE_PARENT_CLASSES_DENDITRIC);
		
	}
	
	private static void printMultipleParentClassesInSignature (MultiMap<OWLClass, OWLClass> multiMap) {
		for ( OWLClass multiParentClass : multiMap.keySet() ) {
			System.out.println("\tMultiple parents class: "+multiParentClass);
			int counter = 1;
			for ( OWLClass multiParentClassFather : multiMap.get(multiParentClass) ) {
				System.out.println("\t\t- Inferred direct ancestor "+counter+": "+multiParentClassFather);
				counter++;
			}
		}	
	}
	
	
}
