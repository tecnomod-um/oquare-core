package oquare.modification;

import static org.junit.Assert.assertTrue;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import oquare.OquareScaleConfiguration;
import um.gwt.shared.oquare.astrid.Interval;
import um.gwt.shared.oquare.astrid.Scale;

public class Test_ScaleConfiguration {

	@Test
	public void test() throws UnsupportedEncodingException, JAXBException {
		// Create the scale to link with the id
		Interval interval = new Interval();
		Scale myScale = new Scale(interval, interval, interval, interval, interval);
		
		// Create the scale configuration
		OquareScaleConfiguration scaleConfig = new OquareScaleConfiguration();
		scaleConfig.linkScale2OquareMetric("oquareMetricId", myScale);
		
		// Validate the default values
		int mapSize = scaleConfig.getScaleMap().keySet().size();
		assertTrue(mapSize == 1);
		System.out.println(mapSize);
		
	}

}
