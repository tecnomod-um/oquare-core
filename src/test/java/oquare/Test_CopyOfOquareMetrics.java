package oquare;

import static org.junit.Assert.assertNotNull;
import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.Test;

public class Test_CopyOfOquareMetrics {

	@Test
	public void test() {
		CopyOfOquareMetrics metrics = null;
		metrics = new CopyOfOquareMetrics("file:"+Test_LoadDefaultTestOntologies.getPizzaOntologyFile().getAbsolutePath());
		assertNotNull(metrics);
	}

}
