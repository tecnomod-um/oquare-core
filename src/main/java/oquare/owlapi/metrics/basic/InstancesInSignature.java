package oquare.owlapi.metrics.basic;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLNamedIndividual;
import org.semanticweb.owlapi.model.OWLOntology;

public class InstancesInSignature {

	private Set<OWLNamedIndividual> ics;

	public InstancesInSignature(OWLOntology ontology) {
		ics = ontology.getIndividualsInSignature();
	}

	// GETTERS AND SETTERS
	
	public Set<OWLNamedIndividual> getIcs() {
		return ics;
	}
	
	public void setIcs(Set<OWLNamedIndividual> ics) {
		this.ics = ics;
	}

}
