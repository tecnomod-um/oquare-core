package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;

public class Test_InferredDirectSuperClassesOfAClass {

	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_THING = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_PIZZA = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_FOOD = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_CHEESEY_PIZZA = 1;
	public static final int EXPECTED_INFERRED_SUPERCLASSES_DENDITRIC = 1;
	
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_THING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Thing";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Pizza";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_FOOD = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Food";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#ArtichokeTopping";
	public static final String EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#CheeseyPizza";
	
	@Test
	public void test_Pizza_ClassThing() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_THING));
		
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
		
		// Print the subclasses
		System.out.println("Inferred superclasses ("+testPizzaClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_THING);
		
	}
	
	@Test
	public void test_Pizza_ClassPizza() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_PIZZA));
		
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
		
		// Print the subclasses
		System.out.println("Inferred superclasses ("+testPizzaClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_PIZZA);
		
	}
	
	@Test
	public void test_Pizza_ClassFood() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_FOOD));
		
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
		
		// Print the subclasses
		System.out.println("Inferred superclasses ("+testPizzaClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_FOOD);
		
	}
	
	@Test
	public void test_Pizza_ClassArtichoke() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_ARTICHOKE_TOPPING));
		
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
		
		// Print the subclasses
		System.out.println("Inferred superclasses ("+testPizzaClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_ARTICHOKE_TOPPING);
		
	}
	
	@Test
	public void test_Pizza_ClassCheeseyPizza() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		
		// Create the class object
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(EXEMPLAR_CLASS_PIZZA_CLASS_CHEESEY_PIZZA));
		
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
		
		// Print the subclasses
		System.out.println("Inferred superclasses ("+testPizzaClass+"): "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
		
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_PIZZA_CLASS_CHEESEY_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();

		// Create the reasoner and classify the ontology
		MyReasoner osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
				
		// Create the class object
		String testUriPizzaClass = Test_InferredAscendingPathsBetweenTwoClasses.LEAF_NODE_URI_DENDITRIC;
		OWLClass testPizzaClass = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(testUriPizzaClass));
				
		// Calculate the metric
		InferredDirectSuperClassesOfAClass iscoac = new InferredDirectSuperClassesOfAClass(ontology, osr.getReasoner(), testPizzaClass);
				
		// Print the subclasses
		System.out.println("Inferred superclasses: "+iscoac.getIsoac().size());
		for ( OWLClass currentSuperClass : iscoac.getIsoac() ) {
			System.out.println("\t- "+currentSuperClass);
		}
				
		// Check the value
		assertTrue(iscoac.getIsoac().size() == EXPECTED_INFERRED_SUPERCLASSES_DENDITRIC);
		
	}
	
}
