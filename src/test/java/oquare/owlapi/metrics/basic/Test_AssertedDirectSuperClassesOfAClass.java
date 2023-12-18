package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

public class Test_AssertedDirectSuperClassesOfAClass {

	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_THING = 0;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_PIZZA = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_FOOD = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CHEESEY_PIZZA = 0;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_DENDITRIC = 0;
	
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_THING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Thing";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Pizza";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_FOOD = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Food";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#ArtichokeTopping";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#CheeseyPizza";
	public static final String EXEMPLAR_CLASS_DENDITRIC = "http://purl.obolibrary.org/obo/FMA_63887";
	
	@Test
	public void test_Pizza_ClassThing() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_THING));
		
		// Calculate the metric
		AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
		
		// Print the superclasses
		System.out.println("Asserted superclasses ("+testPizzaClass+"): "+iscoac.getAdsuperc().size());
		for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_THING);
		
	}

	@Test
	public void test_Pizza_ClassPizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA));
		
		// Calculate the metric
		AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
		
		// Print the superclasses
		System.out.println("Asserted superclasses ("+testPizzaClass+"): "+iscoac.getAdsuperc().size());
		for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_PIZZA);
		
	}
	
	@Test
	public void test_Pizza_ClassFood() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_FOOD));
		
		// Calculate the metric
		AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
		
		// Print the superclasses
		System.out.println("Asserted superclasses ("+testPizzaClass+"): "+iscoac.getAdsuperc().size());
		for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_FOOD);
		
	}
	
	@Test
	public void test_Pizza_ClassArtichokeTopping() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING));
		
		// Calculate the metric
		AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
		
		// Print the superclasses
		System.out.println("Asserted superclasses ("+testPizzaClass+"): "+iscoac.getAdsuperc().size());
		for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING);
		
	}
	
	@Test
	public void test_Pizza_ClassCheeseyPizza() throws OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA));
		
		// Calculate the metric
		AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
		
		// Print the superclasses
		System.out.println("Asserted superclasses ("+testPizzaClass+"): "+iscoac.getAdsuperc().size());
		for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CHEESEY_PIZZA);
		
	}
	
	@Test
	public void test_Denditric() throws OWLOntologyCreationException {
		
		// Get the exemplar
		// Get the exemplar
				OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

				// Create the class object
				OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_DENDITRIC));
				
				// Calculate the metric
				AssertedDirectSuperClassesOfAClass iscoac = new AssertedDirectSuperClassesOfAClass(ontology, testPizzaClass);
				
				// Print the superclasses
				System.out.println("Asserted superclasses: "+iscoac.getAdsuperc().size());
				for ( OWLClass currentSuperClass : iscoac.getAdsuperc() ) {
					System.out.println("\t- "+currentSuperClass);
				}
				
				// Check the value
				assertTrue(iscoac.getAdsuperc().size() == EXPECTED_INFERRED_SUPERCLASSES_DENDITRIC);
		
	}
	
}
