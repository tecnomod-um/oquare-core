package oquare.modification;

import java.util.HashMap;
import java.util.Map;

import um.gwt.shared.oquare.astrid.Scale;

public class OquareScaleConfiguration {

	private Map<String, Scale> scaleMap = null;
	
	public OquareScaleConfiguration () {
		this.scaleMap = new HashMap<String, Scale>();
	}
	
	public void linkScale2OquareMetric (String oquareMetricId, Scale scale) {
		if ( ! scaleMap.containsKey(oquareMetricId) ) {
			scaleMap.put(oquareMetricId, scale);
		}
		else {
			throw new IllegalStateException("The metric \""+oquareMetricId+"\" has already had an associated scale.");
		}		
	}
	
	// GETTERS AND SETTERS
	
	public Map<String, Scale> getScaleMap() {
		return scaleMap;
	}
	
	
	public Scale getScale (String key) {
		return this.getScaleMap().get(key);
	}
	
}
