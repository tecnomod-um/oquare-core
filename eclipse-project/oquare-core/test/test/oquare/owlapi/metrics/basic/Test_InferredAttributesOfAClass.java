package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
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
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class Test_InferredAttributesOfAClass {

	public static final String CLASS_DEEP_PAN_BASE = "http://www.co-ode.org/ontologies/pizza/pizza.owl#DeepPanBase";
	public static final String CLASS_ICE_CREAM = "http://www.co-ode.org/ontologies/pizza/pizza.owl#IceCream";
	public static final int EXPECTED_ATTRIBUTES_DEEP_PAN_BASE = 5;
	public static final int EXPECTED_ATTRIBUTES_ICE_CREAM = 6;
	
	public static OWLOntology pizzaOntology = null;
	public static MyReasoner pizzaReasoner = null;
	public static InferredClassesInTheDomainOfProperties icitdop = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws ReasonerException, OWLOntologyCreationException {
		pizzaOntology = Test_LoadDefaultTestOntologies.getPizzaOntology();
		pizzaReasoner = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, pizzaOntology, InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		icitdop = new InferredClassesInTheDomainOfProperties(pizzaOntology, pizzaReasoner.getReasoner(), new PropertiesInSignature(pizzaOntology));
		assertNotNull(pizzaOntology);
		assertNotNull(pizzaReasoner);
		assertNotNull(icitdop);
	}
	
	@Test
	public void test_Pizza_DeepPanBase() throws OWLOntologyCreationException {
		OWLClass deepPanBase = pizzaOntology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(CLASS_DEEP_PAN_BASE));
		process(pizzaOntology, 
				pizzaReasoner.getReasoner(),
				icitdop,
				deepPanBase, 
				EXPECTED_ATTRIBUTES_DEEP_PAN_BASE);
	}

	@Test
	public void test_Pizza_IceCream() throws OWLOntologyCreationException {
		OWLClass iceCream = pizzaOntology.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create(CLASS_ICE_CREAM));
		process(pizzaOntology, 
				pizzaReasoner.getReasoner(),
				icitdop,
				iceCream, 
				EXPECTED_ATTRIBUTES_ICE_CREAM);
	}
	
	private void process (OWLOntology owlOntology, OWLReasoner reasoner, InferredClassesInTheDomainOfProperties icitdop, OWLClass owlClass, int expectedValue) {
		// Get the doamin of object properties
		System.out.println(owlClass);
		InferredAttributesOfAClass atts = new InferredAttributesOfAClass(owlOntology, reasoner, owlClass, icitdop);
						
		// Check the result
		System.out.println("Attributes of the class"+owlClass+": "+atts.getAtts().size());
		for ( @SuppressWarnings("rawtypes") OWLProperty p : atts.getAtts() ) {
			System.out.println("\t"+p);
		}
		assertTrue(atts.getAtts().size() == expectedValue);
		
	}
	
}
