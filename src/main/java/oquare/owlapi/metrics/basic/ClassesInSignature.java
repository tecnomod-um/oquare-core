package oquare.owlapi.metrics.basic;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;

public class ClassesInSignature {

	private static final Boolean INCLUDE_IMPORTS_CLOSURE = true;
	
	private Set<OWLClass> ocs; 
	
	public ClassesInSignature (OWLOntology ontology) {
		ocs = ontology.getClassesInSignature(INCLUDE_IMPORTS_CLOSURE);
		OWLClass thing = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		if ( ! ocs.contains(thing) ) {
			ocs.add(thing);
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getOcs() {
		return ocs;
	}
	
}
