package oquare.owlapi.metrics.basic;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;

public class ObjectPropertiesInSignature {

	private static final boolean INCLUDE_IMPORTS_CLOSURE = true;
	
	private Set<OWLObjectProperty> ops = null;
	
	public ObjectPropertiesInSignature (OWLOntology ontology) {
		ops = ontology.getObjectPropertiesInSignature(INCLUDE_IMPORTS_CLOSURE);
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLObjectProperty> getOps() {
		return ops;
	}
	
	public void setOps(Set<OWLObjectProperty> ops) {
		this.ops = ops;
	}
	
}
