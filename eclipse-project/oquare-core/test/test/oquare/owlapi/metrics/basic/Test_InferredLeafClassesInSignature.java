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

public class Test_InferredLeafClassesInSignature {

	public static final int EXPECTED_LEAF_CLASSES_PIZZA = 65;
	public static final int EXPECTED_LEAF_CLASSES_DENDITRIC = 114;
	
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
		InferredLeafClassesInSignature lcs = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
        
		// Check the result
		System.out.println("Inferred leaf classes in signature: "+lcs.getLcs().size());
		for ( OWLClass currentSuperClass : lcs.getLcs() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(lcs.getLcs().size() == EXPECTED_LEAF_CLASSES_PIZZA);
		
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
		InferredLeafClassesInSignature lcs = new InferredLeafClassesInSignature(ontology, osr.getReasoner());
        
		// Check the result
		System.out.println("Inferred leaf classes in signature: "+lcs.getLcs().size());
		for ( OWLClass currentSuperClass : lcs.getLcs() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(lcs.getLcs().size() == EXPECTED_LEAF_CLASSES_DENDITRIC);
		
	}
	
}
