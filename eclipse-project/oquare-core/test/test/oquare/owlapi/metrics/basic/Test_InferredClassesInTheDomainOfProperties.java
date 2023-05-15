package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class Test_InferredClassesInTheDomainOfProperties {

	public static final String OBJECT_PROPERTY_HAS_BASE = "<http://www.co-ode.org/ontologies/pizza/pizza.owl#hasBase>";
	public static final String OBJECT_PROPERTY_HAS_SPICINESS = "<http://www.co-ode.org/ontologies/pizza/pizza.owl#hasSpiciness>";
	public static final String OBJECT_PROPERTY_IS_BASE_OF = "<http://www.co-ode.org/ontologies/pizza/pizza.owl#isBaseOf>";
	public static final int EXPECTED_CLASSES_IN_HAS_BASE_DOMAIN = 37;
	public static final int EXPECTED_CLASSES_IN_HAS_SPICINESS_DOMAIN = 100;
	public static final int EXPECTED_CLASSES_IN_IS_BASE_OF_DOMAIN = 3;
	
	public static OWLOntology ontology;
	public static MyReasoner osr = null;
	public static OWLObjectProperty hasBase = null;
	public static OWLObjectProperty hasSpiciness = null;
	public static OWLObjectProperty isBaseOf = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws ReasonerException, OWLOntologyCreationException {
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
		for ( OWLObjectProperty op : ontology.getObjectPropertiesInSignature() ) {
			if ( op.toString().compareTo(OBJECT_PROPERTY_HAS_BASE) == 0 ) {
				hasBase = op;
			} else if ( op.toString().compareTo(OBJECT_PROPERTY_HAS_SPICINESS) == 0 ) {
				hasSpiciness = op;
			} else if ( op.toString().compareTo(OBJECT_PROPERTY_IS_BASE_OF) == 0 ) {
				isBaseOf = op;
			}
		}
		assertNotNull(hasBase);
		assertNotNull(hasSpiciness);
		assertNotNull(isBaseOf);
	}
	
	@Test
	public void test_Pizza_HasBase() throws OWLOntologyCreationException {
		process(hasBase, EXPECTED_CLASSES_IN_HAS_BASE_DOMAIN);
	}

	@Test
	public void test_Pizza_HasSpiciness() throws OWLOntologyCreationException {
		process(hasSpiciness, EXPECTED_CLASSES_IN_HAS_SPICINESS_DOMAIN);
	}
	
	@Test
	public void test_Pizza_IsBaseOn() throws OWLOntologyCreationException {
		process(isBaseOf, EXPECTED_CLASSES_IN_IS_BASE_OF_DOMAIN);
	}
	
	private void process (@SuppressWarnings("rawtypes") OWLProperty p, int expectedValue) {
		// Get the doamin of object properties
		System.out.println(p);
		InferredClassesInTheDomainOfAProperty domain = new InferredClassesInTheDomainOfAProperty(ontology, osr.getReasoner(), p);
						
		// Check the result
		System.out.println("Classes in the domain of "+p+": "+domain.getDcs().size());
		assertTrue(domain.getDcs().size() == expectedValue);
	}
	
}
