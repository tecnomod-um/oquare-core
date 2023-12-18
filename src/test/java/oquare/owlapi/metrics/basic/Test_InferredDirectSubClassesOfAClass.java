package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;
import oquare.owlapi.Test_LoadDefaultTestOntologies;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class Test_InferredDirectSubClassesOfAClass {

	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_THING = 2;
	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_PIZZA = 9;
	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_FOOD = 3;
	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING = 0;
	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_CHEESEY_PIZZA = 22;
	public static final int EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_AMERICAN = 0;
	public static final int EXPECTED_INFERRED_SUBCLASSES_DENDITRIC = 0;
	
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Pizza";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_FOOD = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Food";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#ArtichokeTopping";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#CheeseyPizza";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_AMERICAN = "http://www.co-ode.org/ontologies/pizza/pizza.owl#American";
	public static final String EXEMPLAR_CLASS_DENDITRIC = null;
	
	public static OWLOntology pizzaOntology = null;
	public static MyReasoner pizzaResoner = null;
	public static OWLOntology dendetricOntology = null;
	public static MyReasoner dendetricResoner = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws ReasonerException, OWLOntologyCreationException {
		// Get Pizza resources
		pizzaOntology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		pizzaResoner = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, pizzaOntology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		assertNotNull(pizzaOntology);
		assertNotNull(pizzaResoner);
		// Get Dendetric resources
		dendetricOntology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		dendetricResoner = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, dendetricOntology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		assertNotNull(dendetricOntology);
		assertNotNull(dendetricResoner);
	}
	
	@Test
	public void test_Pizza_ClassThing() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				pizzaOntology.getOWLOntologyManager().getOWLDataFactory().getOWLThing(), 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_THING);
	}
	
	@Test
	public void test_Pizza_ClassPizza() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA, 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_PIZZA);
	}
	
	@Test
	public void test_Pizza_ClassFood() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				EXEMPLAR_CLASS_PIZZA_CLASS_FOOD, 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_FOOD);
	}
	
	@Test
	public void test_Pizza_ClassArtichoke() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING, 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING);
	}
	
	@Test
	public void test_Pizza_ClassCheeseyPizza() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA, 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_CHEESEY_PIZZA);
	}

	@Test
	public void test_Pizza_ClassAmerican() throws OWLOntologyCreationException {
		process(pizzaOntology, 
				pizzaResoner.getReasoner(), 
				EXEMPLAR_CLASS_PIZZA_CLASS_AMERICAN, 
				EXPECTED_INFERRED_SUBCLASSES_PIZZA_CLASS_AMERICAN);	
	}
	
	private void process(OWLOntology owlOntology, OWLReasoner owlReasoner, String owlClass, int expectedValue) {
		// Create the class object
		OWLClass testClass = owlOntology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(owlClass));
		process(owlOntology, owlReasoner, testClass, expectedValue);
	}
	
	private void process(OWLOntology owlOntology, OWLReasoner owlReasoner, OWLClass owlClass, int expectedValue) {
				
		// Calculate the metric
		InferredDirectSubClassesOfAClass iscoac = new InferredDirectSubClassesOfAClass(owlOntology, owlReasoner, owlClass);
			
		// Print the subclasses
		System.out.println("Running OWL API...");
		System.out.println();
		System.out.println("Inferred subclasses ("+owlClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
				
		// Check the value
		assertTrue(iscoac.getIsoac().size() == expectedValue);
	}
	
}
