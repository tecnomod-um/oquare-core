package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.util.MultiMap;

public class Test_AssertedMultipleParentClassesInSignature {

	public static final int EXPECTED_ASSERTED_MULTIPLE_PARENT_CLASSES_PIZZA = 1;
	public static final int EXPECTED_ASSERTED_MULTIPLE_PARENT_CLASSES_DENDITRIC = 0;
	
	@Test
	public void test_Pizza() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
	
		// Obtain the leaf classes
		AssertedMultipleParentClassesInSignature mpc;
		mpc = new AssertedMultipleParentClassesInSignature(ontology);
       
		// Print the result
		printMultipleParentClassesInSignature(mpc.getAmpc());
				
		// Check the result
		System.out.println(mpc.getAmpc().keySet().size());
		assertTrue(mpc.getAmpc().keySet().size() == EXPECTED_ASSERTED_MULTIPLE_PARENT_CLASSES_PIZZA);		
	}

	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
		// Obtain the leaf classes
		AssertedMultipleParentClassesInSignature mpc;
		mpc = new AssertedMultipleParentClassesInSignature(ontology);
        
		// Print the result
		printMultipleParentClassesInSignature(mpc.getAmpc());
				
		// Check the result
		System.out.println(mpc.getAmpc().keySet().size());
		assertTrue(mpc.getAmpc().keySet().size() == EXPECTED_ASSERTED_MULTIPLE_PARENT_CLASSES_DENDITRIC);
	}
	
	private static void printMultipleParentClassesInSignature (MultiMap<OWLClass, OWLClass> multiMap) {
		for ( OWLClass multiParentClass : multiMap.keySet() ) {
			System.out.println(multiParentClass);
			for ( OWLClassExpression multiParentClassFather : multiMap.get(multiParentClass) ) {
				System.out.println("\t"+multiParentClassFather);
			}
		}	
	}
	
}
