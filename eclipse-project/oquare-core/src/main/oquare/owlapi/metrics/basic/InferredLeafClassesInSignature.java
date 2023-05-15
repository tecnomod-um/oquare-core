package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredLeafClassesInSignature {

	private static final Boolean DIRECT_SUBCLASSES = false;
	
	private Set<OWLClass> lcs;
	
	public InferredLeafClassesInSignature (OWLOntology ontology, OWLReasoner reasoner) {
		
		// Create the leaf class set
		lcs = new HashSet<OWLClass>();
		
		// Get the classes in signature
		ClassesInSignature cs = new ClassesInSignature(ontology);	 
		
		// Check leaf class condition
		for ( OWLClass currentClass : cs.getOcs() ) {
			Set<OWLClass> descendants = reasoner.getSubClasses(currentClass, DIRECT_SUBCLASSES).getFlattened();
			if ( ( descendants.size() == 1 ) && (descendants.iterator().next().isOWLNothing()) ) {
				lcs.add(currentClass);
			}
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getLcs() {
		return lcs;
	}
	
	public void setLcs(Set<OWLClass> lcs) {
		this.lcs = lcs;
	}
	
}
