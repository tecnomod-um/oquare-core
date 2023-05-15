package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.MultiMap;

public class AggregatedOfInferredDirectSuperClassesOfLeafClasses {

	private MultiMap<OWLClass, OWLClass> mpc;
	
	public AggregatedOfInferredDirectSuperClassesOfLeafClasses (OWLOntology ontology, OWLReasoner reasoner) {
		
		// Create the multiple parent classes set
		mpc = new MultiMap<OWLClass, OWLClass>();
		
		// Obtain the set of leaf classes in signature
		InferredLeafClassesInSignature lcis = new InferredLeafClassesInSignature(ontology, reasoner);
		for ( OWLClass currentClass : lcis.getLcs() ) {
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
