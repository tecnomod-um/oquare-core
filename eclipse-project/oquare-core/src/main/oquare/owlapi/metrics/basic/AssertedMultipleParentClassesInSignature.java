package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.util.MultiMap;

public class AssertedMultipleParentClassesInSignature {

	private MultiMap<OWLClass, OWLClass> ampc;
	
	public AssertedMultipleParentClassesInSignature (OWLOntology ontology) {

		// Create the multiple parent classes set
		ampc = new MultiMap<OWLClass, OWLClass>();

		// Get the classes in signature
		ClassesInSignature cs = new ClassesInSignature(ontology);

		// Check leaf class condition
		for ( OWLClass currentClass : cs.getOcs() ) {
			AssertedDirectSuperClassesOfAClass adscoac;
			adscoac = new AssertedDirectSuperClassesOfAClass(ontology, currentClass);
			if ( adscoac.getAdsuperc().size() > 1 ) {
				ampc.putAll(currentClass, adscoac.getAdsuperc());
			}
		}

	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, OWLClass> getAmpc() {
		return ampc;
	}
	
}
