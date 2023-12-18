package oquare.owlapi.metrics.basic;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLOntology;

public class DataPropertiesInSignature {

	private static final boolean INCLUDE_IMPORTS_CLOSURE = true;
	
	private Set<OWLDataProperty> dps = null;
	
	public DataPropertiesInSignature (OWLOntology ontology) {
		dps = ontology.getDataPropertiesInSignature(INCLUDE_IMPORTS_CLOSURE);
	}
	
	// GETTERS AND SETTERS
		
	public Set<OWLDataProperty> getDps() {
		return dps;
	}
	
}
