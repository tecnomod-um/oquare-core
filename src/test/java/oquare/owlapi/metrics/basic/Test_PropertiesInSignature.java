package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_PropertiesInSignature {

	public static final int EXPECTED_PROPERTIES_PIZZA = 8;
	public static final int EXPECTED_PROPERTIES_DENDITRIC = 9;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Calculate the metric
		PropertiesInSignature pis = new PropertiesInSignature(ontology);
		
		// Print the results
		System.out.println("Number of properties in signature: "+pis.getPs());
		System.out.println("\t- Number of object properties in signature: "+pis.getOps().size());
		System.out.println("\t- Number of data properties in signature: "+pis.getDps().size());
				
		// Check the result
		assertTrue(pis.getPs().size() == (pis.getDps().size()+pis.getOps().size()));
		assertTrue(pis.getPs().size() == EXPECTED_PROPERTIES_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Calculate the metric
		PropertiesInSignature pis = new PropertiesInSignature(ontology);
		
		// Print the results
		System.out.println("Number of properties in signature: "+pis.getPs());
		System.out.println("\t- Number of object properties in signature: "+pis.getOps().size());
		System.out.println("\t- Number of data properties in signature: "+pis.getDps().size());
						
		// Check the result
		assertTrue(pis.getPs().size() == (pis.getDps().size()+pis.getOps().size()));
		assertTrue(pis.getPs().size() == EXPECTED_PROPERTIES_DENDITRIC);
		
	}

	
}
