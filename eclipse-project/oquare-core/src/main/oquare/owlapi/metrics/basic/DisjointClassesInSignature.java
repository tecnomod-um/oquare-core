package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;

public class DisjointClassesInSignature {

	private Set<OWLClass> dijcs; 
	
	public DisjointClassesInSignature (OWLOntology ontology) {
		dijcs = new HashSet<OWLClass>();
		Set<OWLClass> ocs = ontology.getClassesInSignature();
		for ( OWLClass oc : ocs ) {
			if ( ! ontology.getDisjointClassesAxioms(oc).isEmpty() ) {
				dijcs.add(oc);
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getDijcs() {
		return dijcs;
	}
	
}
