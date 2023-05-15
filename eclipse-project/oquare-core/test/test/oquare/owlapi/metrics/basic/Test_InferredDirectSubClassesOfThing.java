package oquare.owlapi.metrics.basic;

import static org.junit.Assert.assertTrue;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.ReasonerException;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class Test_InferredDirectSubClassesOfThing {

	public static final int EXPECTED_INFERRED_THING_DESCENDANT_PIZZA = 2;
	public static final int EXPECTED_INFERRED_THING_DESCENDANT_DENDITRIC = 6;
	public static final int EXPECTED_INFERRED_THING_DESCENDANT_ZFA = 55;
	
	@Test
	public void test_Zfa() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getZFAOntology();
		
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
		
		// Calculate the metric
		InferredDirectSubClassesOfThing isct = new InferredDirectSubClassesOfThing(ontology, osr.getReasoner());
		
		// Print the subclasses
		System.out.println("Inferred subclasses of Thing: "+isct.getIsot().size());
		for ( OWLClass currentSubclass : isct.getIsot() ) {
			System.out.println("\t- "+currentSubclass);
		}
		
		// Check the value
		assertTrue(isct.getIsot().size() == EXPECTED_INFERRED_THING_DESCENDANT_ZFA);
		
	}
	
	@Test
	public void test_Pizza() throws ReasonerException, OWLOntologyCreationException {
		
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
		
		// Calculate the metric
		InferredDirectSubClassesOfThing isct = new InferredDirectSubClassesOfThing(ontology, osr.getReasoner());
		
		// Print the subclasses
		System.out.println("Inferred subclasses of Thing: "+isct.getIsot().size());
		for ( OWLClass currentSubclass : isct.getIsot() ) {
			System.out.println("\t- "+currentSubclass);
		}
		
		// Check the value
		assertTrue(isct.getIsot().size() == EXPECTED_INFERRED_THING_DESCENDANT_PIZZA);
		
	}

	@Test
	public void test_Denditric() throws ReasonerException, OWLOntologyCreationException {
		
		// Get the exemplar
		OWLOntology ontology = Test_LoadDefaultTestOntologies.getDendriticCellOntology();
		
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
				
		// Calculate the metric
		InferredDirectSubClassesOfThing isct = new InferredDirectSubClassesOfThing(ontology, osr.getReasoner());

		// Print the subclasses
		System.out.println("Inferred subclasses of Thing: "+isct.getIsot().size());
		for ( OWLClass currentSubclass : isct.getIsot() ) {
			System.out.println("\t- "+currentSubclass);
		}
				
		// Check the value
		assertTrue(isct.getIsot().size() == EXPECTED_INFERRED_THING_DESCENDANT_DENDITRIC);
		
	}
	
}
