package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLNamedIndividual;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_InstancesInSignature {

	public static final int EXPECTED_INSTANCES_PIZZA = 5;
	public static final int EXPECTED_INSTANCES_DENDITRIC = 1;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Calculate the metric
		InstancesInSignature iis = new InstancesInSignature(ontology);
		
		// Print the results
		System.out.println("Number of instances in signature: "+iis.getIcs().size());
		for ( OWLNamedIndividual currentInstance : iis.getIcs() ) {
			System.out.println("\t- "+currentInstance);
		}
		
		// Check the result
		assertTrue(iis.getIcs().size() == EXPECTED_INSTANCES_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Calculate the metric
		InstancesInSignature iis = new InstancesInSignature(ontology);
		
		// Print the results
		System.out.println("Number of instances in signature: "+iis.getIcs().size());
		for ( OWLNamedIndividual currentInstance : iis.getIcs() ) {
			System.out.println("\t- "+currentInstance);
		}
		
		// Check the result
		assertTrue(iis.getIcs().size() == EXPECTED_INSTANCES_DENDITRIC);
		
	}

	
}
