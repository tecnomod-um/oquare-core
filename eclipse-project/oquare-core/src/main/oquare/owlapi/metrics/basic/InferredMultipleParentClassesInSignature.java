package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.MultiMap;

public class InferredMultipleParentClassesInSignature {

	private MultiMap<OWLClass, OWLClass> impc;
	
	public InferredMultipleParentClassesInSignature (OWLOntology ontology, OWLReasoner reasoner) {
		
		// Create the multiple parent classes set
		impc = new MultiMap<OWLClass, OWLClass>();
		
		// Get the classes in signature
		ClassesInSignature cs = new ClassesInSignature(ontology);	 
		
		// Obtain inferred super-classes 
		for ( OWLClass currentClass : cs.getOcs() ) {
			InferredDirectSuperClassesOfAClass idscoac;
			idscoac = new InferredDirectSuperClassesOfAClass(ontology, reasoner, currentClass);
			if ( idscoac.getIsoac().size() > 1 ) {
				impc.putAll(currentClass, idscoac.getIsoac());
			}
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, OWLClass> getImpc() {
		return impc;
	}
	
}
