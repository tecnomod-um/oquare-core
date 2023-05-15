package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.MultiMap;

public class AggregatedOfInferredDirectSuperClasses {

	private MultiMap<OWLClass, OWLClass> mpc;
	
	public AggregatedOfInferredDirectSuperClasses (OWLOntology ontology, OWLReasoner reasoner) {
		
		// Create the multiple parent classes set
		mpc = new MultiMap<OWLClass, OWLClass>();
				
		// Obtain the set of classes in the signature
		ClassesInSignature cis = new ClassesInSignature(ontology);
		for ( OWLClass currentClass : cis.getOcs() ) {
			InferredDirectSuperClassesOfAClass idscoac;
			idscoac = new InferredDirectSuperClassesOfAClass(ontology, reasoner, currentClass);
			mpc.putAll(currentClass, idscoac.getIsoac());
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, OWLClass> getMpc() {
		return mpc;
	}
	
}
