package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredDirectSubClassesOfAClass {

	private Set<OWLClass> isoac = null;
	
	public InferredDirectSubClassesOfAClass(OWLOntology ontology, OWLReasoner reasoner, OWLClass owlClass) {
		// Obtain super-classes of Thing
		isoac = reasoner.getSubClasses(owlClass, true).getFlattened(); 
		// Remove owl:Nothing
		if ( ( isoac.size() == 1 ) ) {
			if ( isoac.iterator().next().isOWLNothing() ) {
				isoac = new HashSet<OWLClass>();
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getIsoac() {
		return isoac;
	}
	
}
