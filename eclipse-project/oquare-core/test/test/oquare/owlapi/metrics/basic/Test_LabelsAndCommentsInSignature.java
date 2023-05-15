package oquare.owlapi.metrics.basic;

import static org.junit.Assert.*;
import oquare.owlapi.Test_LoadDefaultTestOntologies;
import oquare.owlapi.metrics.basic.LabelsAndCommentsInSignature;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_LabelsAndCommentsInSignature {

	public static final int EXPECTED_LABELS_PIZZA = 95;
	public static final int EXPECTED_LABELS_DENDITRIC = 147;
	
	public static final int EXPECTED_COMMENTS_PIZZA = 19;
	public static final int EXPECTED_COMMENTS_DENDITRIC = 22;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Obtain the classes in signature
		ClassesInSignature cis = new ClassesInSignature(ontology);
		
		// Calculate the metric
		LabelsAndCommentsInSignature ontLabelsAndComments = new LabelsAndCommentsInSignature(ontology, cis);
		
		// Print the result
		int value = ontLabelsAndComments.getCs().size()+ontLabelsAndComments.getLs().size();
		System.out.println("Number of labels and comments in signature: "+value);
		System.out.println("\t- Number of labels and comments in signature: "+ontLabelsAndComments.getLs().size());
		System.out.println("\t- Number of labels and comments in signature: "+ontLabelsAndComments.getCs().size());
		
		// Check the result
		assertTrue(ontLabelsAndComments.getLs().size() == EXPECTED_LABELS_PIZZA);
		assertTrue(ontLabelsAndComments.getCs().size() == EXPECTED_COMMENTS_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Obtain the classes in signature
		ClassesInSignature cis = new ClassesInSignature(ontology);
		
		// Calculate the metric
		LabelsAndCommentsInSignature ontLabelsAndComments = new LabelsAndCommentsInSignature(ontology, cis);
		
		// Print the result
		int value = ontLabelsAndComments.getCs().size()+ontLabelsAndComments.getLs().size();
		System.out.println("Number of labels and comments in signature: "+value);
		System.out.println("\t- Number of labels and comments in signature: "+ontLabelsAndComments.getLs().size());
		System.out.println("\t- Number of labels and comments in signature: "+ontLabelsAndComments.getCs().size());
		
		// Check the result
		assertTrue(ontLabelsAndComments.getLs().size() == EXPECTED_LABELS_DENDITRIC);
		assertTrue(ontLabelsAndComments.getCs().size() == EXPECTED_COMMENTS_DENDITRIC);
		
	}

	
}
