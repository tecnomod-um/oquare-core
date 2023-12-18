package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_DisjointClassesInSignature {

	public static final int EXPECTED_DISJOINT_CLASSES_PIZZA = 77;
	public static final int EXPECTED_DISJOINT_CLASSES_DENDITRIC = 0;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		// Calculate the metric
		DisjointClassesInSignature ontDsjClasses = new DisjointClassesInSignature(ontology);
		System.out.println("Defined classes in "+ontology+": "+ontDsjClasses.getDijcs().size());
		assertTrue(ontDsjClasses.getDijcs().size() == EXPECTED_DISJOINT_CLASSES_PIZZA);
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		// Calculate the metric
		DisjointClassesInSignature ontDsjClasses = new DisjointClassesInSignature(ontology);
		System.out.println("Defined classes in "+ontology+": "+ontDsjClasses.getDijcs().size());
		assertTrue(ontDsjClasses.getDijcs().size() == EXPECTED_DISJOINT_CLASSES_DENDITRIC);
	}

	
}
