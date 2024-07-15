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

public class Test_SubClassOf_Asserted {

	public static final String PIZZA_ONTOLOGY_CLASS_FOOD = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Food";
	public static final String PIZZA_ONTOLOGY_CLASS_PIZZA = "http://www.co-ode.org/ontologies/pizza/pizza.owl#Pizza";
	
	private static OWLOntology ontology;
	private static OWLClass pizzaOntologyClassFood;
	private static OWLClass pizzaOntologyClassPizza;
	
	@BeforeClass
	public static void setUpOneTime () throws OWLOntologyCreationException {
		// Get the ontology
		ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		// Get the classes as OWL API objects
		pizzaOntologyClassFood = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(PIZZA_ONTOLOGY_CLASS_FOOD));
		pizzaOntologyClassPizza = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(PIZZA_ONTOLOGY_CLASS_PIZZA));
	}
	
	@Test
	public void test_FoodClass() throws OWLOntologyCreationException {
		System.out.println("Running OWL API...");
		System.out.println();
		System.out.println("Asserted subClassOf "+pizzaOntologyClassFood);
		
		Set<OWLClassExpression> subClasses = EntitySearcher.getSubClasses(pizzaOntologyClassFood, ontology).collect(Collectors.toSet());
		for ( OWLClassExpression currentSubClass : subClasses ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();
	}
	
	@Test
	public void test_PizzaClass() throws OWLOntologyCreationException {
		System.out.println("Running OWL API...");
		System.out.println();
		System.out.println("Asserted subClassOf "+pizzaOntologyClassPizza);
		Set<OWLClassExpression> subClasses = EntitySearcher.getSubClasses(pizzaOntologyClassPizza, ontology).collect(Collectors.toSet());
		for ( OWLClassExpression currentSubClass : subClasses ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();
	}

}
