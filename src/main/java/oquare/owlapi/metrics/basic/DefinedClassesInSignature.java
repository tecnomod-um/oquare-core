package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;

import um.owlapiextension.reasoning.MyReasoner;

public class DefinedClassesInSignature {

	private Set<OWLClass> defcs; 
	
	public DefinedClassesInSignature (OWLOntology ontology, MyReasoner myreasoner, ClassesInSignature clsInSignature) {
		defcs = new HashSet<OWLClass>();
		for ( OWLClass oc : clsInSignature.getOcs() ) {
			if ( myreasoner == null ) {
				if ( ! ontology.getEquivalentClassesAxioms(oc).isEmpty() ) {
					defcs.add(oc);
				}
			}
			else {
				if ( myreasoner.getReasoner().getEquivalentClasses(oc).getSize() > 1 ) {
					defcs.add(oc);
				}
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getDefcs() {
		return defcs;
	}
	
}
