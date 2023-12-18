package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_UsageOfPropertiesInSignature {

	public static final int EXPECTED_USAGE_PROPERTIES_PIZZA = 231;
	public static final int EXPECTED_USAGE_PROPERTIES_DENDITRIC = 242;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		
		// Obtain the properties in the signature
		PropertiesInSignature pis = new PropertiesInSignature(ontology);
		
		// Calculate the metric
		UsageOfPropertiesInSignature uopis = new UsageOfPropertiesInSignature(ontology, pis);
		
		// Print the results
		int value = uopis.getDataPropertyUsage()+uopis.getObjectPropertyUsage();
		System.out.println("Number of usages of properties in signature: "+value);
		System.out.println("\t- Number of object properties in signature: "+uopis.getOpum().keySet().size());
		System.out.println("\t- Usage number of object properties in signature: "+uopis.getDataPropertyUsage());
		System.out.println("\t- Number of data properties in signature: "+uopis.getDpum().keySet().size());
		System.out.println("\t- Usage number of data properties in signature: "+uopis.getObjectPropertyUsage());
				
		// Check the result
		assertTrue((uopis.getDpum().keySet().size()+uopis.getOpum().keySet().size()) == Test_PropertiesInSignature.EXPECTED_PROPERTIES_PIZZA);
		assertTrue(value == EXPECTED_USAGE_PROPERTIES_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Obtain the properties in the signature
		PropertiesInSignature pis = new PropertiesInSignature(ontology);
				
		// Calculate the metric
		UsageOfPropertiesInSignature uopis = new UsageOfPropertiesInSignature(ontology, pis);
		
		// Print the results
		int value = uopis.getDataPropertyUsage()+uopis.getObjectPropertyUsage();
		System.out.println("Number of usages of properties in signature: "+value);
		System.out.println("\t- Number of object properties in signature: "+uopis.getOpum().keySet().size());
		System.out.println("\t- Usage number of object properties in signature: "+uopis.getDataPropertyUsage());
		System.out.println("\t- Number of data properties in signature: "+uopis.getDpum().keySet().size());
		System.out.println("\t- Usage number of data properties in signature: "+uopis.getObjectPropertyUsage());
						
		// Check the result
		assertTrue((uopis.getDpum().keySet().size()+uopis.getOpum().keySet().size()) == Test_PropertiesInSignature.EXPECTED_PROPERTIES_DENDITRIC);
		assertTrue(value == EXPECTED_USAGE_PROPERTIES_DENDITRIC);
		
	}

	
}
