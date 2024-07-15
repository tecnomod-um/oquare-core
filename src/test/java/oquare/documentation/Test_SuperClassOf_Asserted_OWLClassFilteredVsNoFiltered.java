package oquare.documentation;

import java.util.Set;
import java.util.stream.Collectors;

import oquare.owlapi.Test_LoadDefaultTestOntologies;
import oquare.owlapi.metrics.basic.AssertedDirectSubClassesOfAClass;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.search.EntitySearcher;

public class Test_SuperClassOf_Asserted_OWLClassFilteredVsNoFiltered {

	private static OWLOntology ontologyPizza;
	private static OWLClass pizzaOntology_PizzaClass;	
	
	@BeforeClass
	public static void setUpOneTime () throws OWLOntologyCreationException {
		// Get the ontology
		ontologyPizza = Test_LoadDefaultTestOntologies.getPizzaOntology();
		// Get the classes as OWL API objects
		pizzaOntology_PizzaClass = ontologyPizza.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(Test_SubClassOf_AssertedVsInferred.PIZZA_ONTOLOGY_CLASS_PIZZA));
	}
	
	@Test
	public void test_PizzaClass() {
		process(ontologyPizza, pizzaOntology_PizzaClass);
		
	}
	
	private void process (OWLOntology owlOntology, OWLClass owlClass) {
		
		System.out.println("Running OWL API...");
		System.out.println();

		// Asserted direct superClasses without filtering
		Set<OWLClassExpression> assertedDirectSuperClasses_NoFiltering = EntitySearcher.getSuperClasses(owlClass, owlOntology).collect(Collectors.toSet());
		System.out.println("Asserted direct superClasses of "+owlClass+" (without filtering): "+assertedDirectSuperClasses_NoFiltering.size());
		for ( OWLClassExpression currentSubClass : assertedDirectSuperClasses_NoFiltering ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();
		
		// Asserted direct superClasses by default
		AssertedDirectSubClassesOfAClass adsc = new AssertedDirectSubClassesOfAClass(owlOntology, owlClass);
		System.out.println("Asserted direct superClasses of "+owlClass+" (oquare default behaviour): "+adsc.getAsoac().size());
		for ( OWLClassExpression currentSubClass : adsc.getAsoac() ) {
			System.out.println("  - "+currentSubClass);
		}
		System.out.println();		
		
	}

}
