package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.MultiMap;

public class AggregatedOfInferredDirectSubClasses {

	private MultiMap<OWLClass, OWLClass> isubcm;
	
	public AggregatedOfInferredDirectSubClasses (OWLOntology ontology, OWLReasoner reasoner) {
		
		// Create the multiple parent classes set
		isubcm = new MultiMap<OWLClass, OWLClass>();
		
		// Obtain the set of classes in the signature
		ClassesInSignature cis = new ClassesInSignature(ontology);
		for ( OWLClass currentClass : cis.getOcs() ) {
			InferredDirectSubClassesOfAClass idscoac;
			idscoac = new InferredDirectSubClassesOfAClass(ontology, reasoner, currentClass);
			isubcm.putAll(currentClass, idscoac.getIsoac());
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, OWLClass> getIsubcm() {
		return isubcm;
	}
	
}
