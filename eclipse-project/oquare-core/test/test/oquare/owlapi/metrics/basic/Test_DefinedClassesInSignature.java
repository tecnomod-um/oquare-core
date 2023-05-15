package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_DefinedClassesInSignature {

	public static final int EXPECTED_DEFINED_CLASSES_PIZZA = 15;
	public static final int EXPECTED_DEFINED_CLASSES_DENDITRIC = 44;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		// Get classes in signature
		ClassesInSignature clsInSignature = new ClassesInSignature(ontology);
		// Calculate the metric
		DefinedClassesInSignature ontDefClasses = new DefinedClassesInSignature(ontology, null, clsInSignature);
		System.out.println("Defined classes in "+ontology+": "+ontDefClasses.getDefcs().size());
		assertTrue(ontDefClasses.getDefcs().size() == EXPECTED_DEFINED_CLASSES_PIZZA);
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		// Get classes in signature
		ClassesInSignature clsInSignature = new ClassesInSignature(ontology);
		// Calculate the metric
		DefinedClassesInSignature ontDefClasses = new DefinedClassesInSignature(ontology, null, clsInSignature);
		System.out.println("Defined classes in "+ontology+": "+ontDefClasses.getDefcs().size());
		assertTrue(ontDefClasses.getDefcs().size() == EXPECTED_DEFINED_CLASSES_DENDITRIC);
	}

	
}
