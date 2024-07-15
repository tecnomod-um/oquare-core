package oquare.documentation;

import java.util.Set;
import java.util.stream.Collectors;

import oquare.owlapi.Test_LoadDefaultTestOntologies;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.ClassExpressionType;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.search.EntitySearcher;

public class Test_SuperClassOf_AssertedVsInferred {

	public static final String PIZZA_ONTOLOGY_CLASS_FOOD = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Food";
	public static final String PIZZA_ONTOLOGY_CLASS_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Pizza";
	public static final String PIZZA_ONTOLOGY_CLASS_MEATYPIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#MeatyPizza";
	public static final String DENDITRIC_ONTOLOGY_CLASS_1 = "http://purl.obolibrary.org/obo/DC_CL_1111000";
	
	private static OWLOntology ontologyPizza;
	private static OWLReasoner reasonerPizza;
	private static OWLOntology ontologyDenditric;
	private static OWLReasoner reasonerDenditric;
	
	private static OWLClass pizzaOntology_ThingClass;
	private static OWLClass pizzaOntology_FoodClass;
	private static OWLClass pizzaOntology_PizzaClass;
	private static OWLClass pizzaOntology_MeatyPizzaClass;
	private static OWLClass denditricOntology_Class1;
	
	@BeforeClass
	public static void setUpOneTime () throws ReasonerException, OWLOntologyCreationException {
		// Get the ontology
		ontologyPizza = Test_LoadDefaultTestOntologies.getPizzaOntology();
		ontologyDenditric = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		// Reason the ontology
		reasonerPizza = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontologyPizza, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL).getReasoner();
		reasonerDenditric = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontologyDenditric, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL).getReasoner();
		// Get the classes as OWL API objects
		pizzaOntology_ThingClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		pizzaOntology_FoodClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(PIZZA_ONTOLOGY_CLASS_FOOD));
		pizzaOntology_PizzaClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(PIZZA_ONTOLOGY_CLASS_PIZZA));
		pizzaOntology_MeatyPizzaClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(PIZZA_ONTOLOGY_CLASS_MEATYPIZZA));
		denditricOntology_Class1 = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(DENDITRIC_ONTOLOGY_CLASS_1));
	}
	
	@Test
	public void test_PizzaOntology_ThingClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, reasonerPizza, pizzaOntology_ThingClass);
	}
	
	@Test
	public void test_PizzaOntology_FoodClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, reasonerPizza, pizzaOntology_FoodClass);
	}
	
	@Test
	public void test_PizzaOntology_PizzaClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, reasonerPizza, pizzaOntology_PizzaClass);
	}
	
	@Test
	public void test_PizzaOntology_MeatyPizzaClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, reasonerPizza, pizzaOntology_MeatyPizzaClass);
	}

	@Test
	public void test_DenditricOntology_Class1() throws OWLOntologyCreationException {
		processClass(ontologyDenditric, reasonerDenditric, denditricOntology_Class1);
	}
	
	private static void processClass (OWLOntology owlOntology, OWLReasoner owlReasoner, OWLClass owlClass) {
		System.out.println("Running OWL API...");
		System.out.println();
		// Asserted direct superClasses
		Set<OWLClassExpression> assertedDirectSuperClasses = EntitySearcher.getSuperClasses(owlClass, owlOntology).collect(Collectors.toSet());
		System.out.println("Asserted direct subClassOf "+owlClass+": "+assertedDirectSuperClasses.size());
		for ( OWLClassExpression currentSuperClass : assertedDirectSuperClasses ) {
			System.out.println("  - "+currentSuperClass);
		}
		// Asserted direct superClasses
		String result = "";
		int classesFilteredCount = 0;
		for ( OWLClassExpression currentSuperClass : assertedDirectSuperClasses ) {
			if ( currentSuperClass.getClassExpressionType() == ClassExpressionType.OWL_CLASS ) {
				result += "  - "+currentSuperClass+"\n";
				classesFilteredCount++;
			}
		}
		result = "Asserted direct subClassOf "+owlClass+" (filtering OWLClass): "+classesFilteredCount+"\n"+result;
		System.out.println(result);
		// Inferred direct superClasses
		System.out.println("Running OWL API and Hermit reasoner...");
		System.out.println();
		Set<OWLClass> inferredDirectSuperClasses = owlReasoner.getSuperClasses(owlClass, true).entities().collect(Collectors.toSet());
		System.out.println("Inferred direct subClassOf "+owlClass+": "+inferredDirectSuperClasses.size());
		for ( OWLClassExpression currentSubClass : inferredDirectSuperClasses ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();
	}
	
}
