package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.util.MultiMap;

public class AggregatedOfAssertedDirectSuperClasses {

	private MultiMap<OWLClass, OWLClass> dsuperpcm;
	
	public AggregatedOfAssertedDirectSuperClasses (OWLOntology ontology) {
		
		// Create the multiple parent classes set
		dsuperpcm = new MultiMap<OWLClass, OWLClass>();
				
		// Obtain the set of classes in the signature
		ClassesInSignature cis = new ClassesInSignature(ontology);
		for ( OWLClass currentClass : cis.getOcs() ) {
			AssertedDirectSuperClassesOfAClass adscoac;
			adscoac = new AssertedDirectSuperClassesOfAClass(ontology, currentClass);
			dsuperpcm.putAll(currentClass, adscoac.getAdsuperc());
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, OWLClass> getDsuperpcm() {
		return dsuperpcm;
	}
	
}
