package oquare.owlapi.metrics.basic;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredDirectSuperClassesOfAClass {

	private Set<OWLClass> isoac = null;
	
	public InferredDirectSuperClassesOfAClass(OWLOntology ontology, OWLReasoner reasoner, OWLClass owlClass) {
		// Obtain super-classes of Thing
		isoac = reasoner.getSuperClasses(owlClass, true).getFlattened(); // FIXME revisar el segundo parámetro
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getIsoac() {
		return isoac;
	}
	
}
