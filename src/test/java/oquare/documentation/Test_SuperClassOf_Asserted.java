package oquare.documentation;

import java.util.Set;
import java.util.stream.Collectors;

import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.search.EntitySearcher;

public class Test_SuperClassOf_Asserted {

	private static OWLOntology ontologyPizza;
	private static OWLClass pizzaOntology_PizzaClass;
	private static OWLClass pizzaOntology_FoodClass;
	private static OWLClass pizzaOntology_MeatyPizzaClass;
	
	@BeforeClass
	public static void setUpOneTime () throws OWLOntologyCreationException {
		// Get the ontology
		ontologyPizza = Test_LoadDefaultTestOntologies.getPizzaOntology();
		// Get the classes as OWL API objects
		pizzaOntology_PizzaClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(Test_SubClassOf_AssertedVsInferred.PIZZA_ONTOLOGY_CLASS_PIZZA));
		pizzaOntology_FoodClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(Test_SubClassOf_AssertedVsInferred.PIZZA_ONTOLOGY_CLASS_FOOD));
		pizzaOntology_MeatyPizzaClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(Test_SubClassOf_AssertedVsInferred.PIZZA_ONTOLOGY_CLASS_MEATYPIZZA));
	}
	
	@Test
	public void test_PizzaClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, pizzaOntology_PizzaClass);
	}
	
	@Test
	public void test_FoodClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, pizzaOntology_FoodClass);
	}
	
	@Test
	public void test_MeatyPizzaClass() throws OWLOntologyCreationException {
		processClass(ontologyPizza, pizzaOntology_MeatyPizzaClass);
	}

	private static void processClass (OWLOntology owlOntology, OWLClass owlClass) {
		System.out.println("Running OWL API...");
		System.out.println();
		// Asserted direct subClasses
		
		Set<OWLClassExpression> assertedDirectSuperClasses = EntitySearcher.getSuperClasses(owlClass, owlOntology).collect(Collectors.toSet());
		System.out.println("Asserted direct superClasses of "+owlClass+": "+assertedDirectSuperClasses.size());
		for ( OWLClassExpression currentSubClass : assertedDirectSuperClasses ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();
	}
	
	
}
