package oquare.owlapi.metrics.basic;

import static org.junit.Assert.*;
import oquare.owlapi.Test_LoadDefaultTestOntologies;
import oquare.owlapi.metrics.basic.ClassesInSignature;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_ClassesInSignature {

	public static final int EXPECTED_CLASSES_PIZZA = 100;
	public static final int EXPECTED_CLASSES_DENDITRIC = 147;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Calculate the metric
		ClassesInSignature ontClasses = new ClassesInSignature(ontology);
		assertTrue(ontClasses.getOcs().size() == EXPECTED_CLASSES_PIZZA);
		
	}
	
}
