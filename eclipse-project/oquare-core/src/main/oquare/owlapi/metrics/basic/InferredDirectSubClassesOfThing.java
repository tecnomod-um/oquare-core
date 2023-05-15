package oquare.owlapi.metrics.basic;

import java.util.Iterator;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredDirectSubClassesOfThing {

	private Set<OWLClass> isot = null;
	
	public InferredDirectSubClassesOfThing(OWLOntology ontology, OWLReasoner reasoner) {
	
		// Create Thing class
		OWLClass thing = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		
		// Calculate the subclasses
		InferredDirectSubClassesOfAClass iscoac = new InferredDirectSubClassesOfAClass(ontology, reasoner, thing);
		
		// Obtain descendant of Thing
		isot = iscoac.getIsoac();
		
		// Select just those classes that are in the signature of the ontology.
		Iterator<OWLClass> it = isot.iterator();
		while ( it.hasNext() ) {
			OWLClass currentClass = it.next();
			boolean isInSignature = false;
			for ( OWLClass classes : ontology.getClassesInSignature() ) {
				if ( classes == currentClass ) {
					isInSignature = true;
					break;
				}
			}
			if ( !isInSignature ) {
				it.remove();
			}
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getIsot() {
		return isot;
	}
	
}
