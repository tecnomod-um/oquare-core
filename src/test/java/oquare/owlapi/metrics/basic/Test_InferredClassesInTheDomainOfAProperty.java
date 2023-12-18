package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.InferenceType;

public class Test_InferredClassesInTheDomainOfAProperty {

	public static final int EXPECTED_NUMBER_OF_PROPERTIES = 8;
	public static final String PROPERTY_HAS_SPICENESS = "http://www.co-ode.org/ontologies/pizza/pizza.owl#hasSpiciness";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_SPICENESS = 100;
	public static final String PROPERTY_HAS_BASE = "http://www.co-ode.org/ontologies/pizza/pizza.owl#hasBase";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_BASE = 37;
	public static final String PROPERTY_HAS_TOPPING = "http://www.co-ode.org/ontologies/pizza/pizza.owl#hasTopping";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_TOPPING = 37;
	public static final String PROPERTY_HAS_INGREDIENT = "http://www.co-ode.org/ontologies/pizza/pizza.owl#hasIngredient";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_INGREDIENT = 92;
	public static final String PROPERTY_IS_BASE_OF = "http://www.co-ode.org/ontologies/pizza/pizza.owl#isIngredientOf";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_BASE_OF = 3;
	public static final String PROPERTY_IS_INGREDIENT_OF = "http://www.co-ode.org/ontologies/pizza/pizza.owl#isIngredientOf";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_INGREDIENT_OF = 92;
	public static final String PROPERTY_IS_TOPPING_OF = "http://www.co-ode.org/ontologies/pizza/pizza.owl#isToppingOf";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_TOPPING_OF = 51;
	public static final String PROPERTY_HAS_COUNTRY_OF_ORIGIN = "http://www.co-ode.org/ontologies/pizza/pizza.owl#hasCountryOfOrigin";
	public static final int EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_COUNTRY_OF_ORIGIN = 100;
	
	public static OWLOntology ontology;
	public static MyReasoner osr = null;
	public static PropertiesInSignature pis = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty hasSpiciness = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty hasBase = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty hasTopping = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty hasIngredient = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty isBaseOf = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty isIngredientOf = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty isToppingOf = null;
	@SuppressWarnings("rawtypes")
	public static OWLProperty hasCountryOfOrigin = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws ReasonerException, OWLOntologyCreationException  {
		ontology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		osr = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, ontology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		pis = new PropertiesInSignature(ontology);
		assertNotNull(ontology);
		assertNotNull(osr);
		assertNotNull(pis);
		// Load the properties..
		hasSpiciness = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_HAS_SPICENESS));
		hasBase = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_HAS_BASE));
		hasTopping = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_HAS_TOPPING));
		hasIngredient = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_HAS_INGREDIENT));
		isBaseOf = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_IS_BASE_OF));
		isIngredientOf = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_IS_INGREDIENT_OF));
		isToppingOf = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_IS_TOPPING_OF));
		hasCountryOfOrigin = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLObjectProperty(IRI.create(PROPERTY_HAS_COUNTRY_OF_ORIGIN));
		assertNotNull(hasSpiciness);
		assertNotNull(hasBase);
		assertNotNull(hasTopping);
		assertNotNull(hasIngredient);
		assertNotNull(isBaseOf);
		assertNotNull(isIngredientOf);
		assertNotNull(isToppingOf);
		assertNotNull(hasCountryOfOrigin);
	}
	
	@Test
	public void test_Pizza_HasBase() throws OWLOntologyCreationException {
		InferredClassesInTheDomainOfProperties domains = new InferredClassesInTheDomainOfProperties(ontology, osr.getReasoner(), pis);
		System.out.println("Number of properties: "+domains.getPropDom().keySet().size());
		assertTrue(domains.getPropDom().keySet().size() == EXPECTED_NUMBER_OF_PROPERTIES);
		// Check the values...
		System.out.println("Property: "+hasSpiciness);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(hasSpiciness).size());
		assertTrue(domains.getPropDom().get(hasSpiciness).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_SPICENESS);
		System.out.println("Property: "+hasBase);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(hasBase).size());
		assertTrue(domains.getPropDom().get(hasBase).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_BASE);
		System.out.println("Property: "+hasTopping);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(hasTopping).size());
		assertTrue(domains.getPropDom().get(hasTopping).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_TOPPING);
		System.out.println("Property: "+hasIngredient);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(hasIngredient).size());
		assertTrue(domains.getPropDom().get(hasIngredient).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_INGREDIENT);
		System.out.println("Property: "+isBaseOf);
		//System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(isBaseOf).size());
		//assertTrue(domains.getPropDom().get(isBaseOf).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_BASE_OF);
		System.out.println("Property: "+isIngredientOf);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(isIngredientOf).size());
		assertTrue(domains.getPropDom().get(isIngredientOf).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_INGREDIENT_OF);
		System.out.println("Property: "+isToppingOf);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(isToppingOf).size());
		assertTrue(domains.getPropDom().get(isToppingOf).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_IS_TOPPING_OF);
		System.out.println("Property: "+hasCountryOfOrigin);
		System.out.println("\tInferred classes in its domain: "+domains.getPropDom().get(hasCountryOfOrigin).size());
		assertTrue(domains.getPropDom().get(hasCountryOfOrigin).size() == EXPECTED_CLASSES_IN_THE_DOMAIN_OF_HAS_COUNTRY_OF_ORIGIN);	
	}
	
}
