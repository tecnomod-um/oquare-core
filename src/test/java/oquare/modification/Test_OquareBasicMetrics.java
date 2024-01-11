package oquare.modification;

import static org.junit.Assert.assertNotNull;

import java.awt.List;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;

import org.apache.commons.io.FileUtils;
import org.junit.Test;

import oquare.OquareBasicMetrics_OwlApi;
import um.library.resources.ResourceInJarAsFile;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class Test_OquareBasicMetrics {


	@Test
	public void test_Pizza() throws Exception {
		File pizza = ResourceInJarAsFile.getResource("pizza_consistent.owl");
		File f = File.createTempFile("numClasesPizza", ".txt");
		OquareBasicMetrics_OwlApi metrics = null;
		ArrayList<String> tipos = new ArrayList<String>();
		tipos.add("CLASS_ASSERTIONS");
		tipos.add("CLASS_HIERARCHY");
		tipos.add("DATA_PROPERTY_ASSERTIONS");
		tipos.add("DATA_PROPERTY_HIERARCHY");
		tipos.add("DIFFERENT_INDIVIDUALS");
		tipos.add("DISJOINT_CLASSES");
		tipos.add("OBJECT_PROPERTY_ASSERTIONS");
		tipos.add("OBJECT_PROPERTY_HIERARCHY");
		tipos.add("SAME_INDIVIDUAL");
		metrics = new OquareBasicMetrics_OwlApi(pizza.getAbsolutePath(), ReasonerType.HERMIT, tipos);
		FileUtils.writeStringToFile(f, metrics.getSumaPadresDirectosClasesStr(true));
		System.out.println(f.getAbsolutePath());
		assertNotNull(metrics);
	}
	
	
}
