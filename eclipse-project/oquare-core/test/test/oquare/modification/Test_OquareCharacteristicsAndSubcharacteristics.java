package oquare.modification;

import static org.junit.Assert.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class Test_OquareCharacteristicsAndSubcharacteristics {

	public static File pizzaOntology;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		pizzaOntology = Test2_CompareBasicMetrics_Jena_vs_Owlapi.pizzaOntology;
	}
	
	@Test
	public void test_OWLApi() throws OWLOntologyCreationException, ReasonerException {
		@SuppressWarnings("unused")
		OquareCharacteristicsAndSubcharacteristics os = null;
		List<String> inferenceType = new ArrayList<String>();
		inferenceType.add("CLASS_HIERARCHY");
		os = new OquareCharacteristicsAndSubcharacteristics(TypeOfProcessing.OWLAPI, pizzaOntology, ReasonerType.HERMIT, inferenceType);
		assertTrue(true);
	}

}
