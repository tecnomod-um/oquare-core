package um.owlapiextension.reasoning;

import java.util.logging.Logger;

import org.semanticweb.HermiT.Configuration;
import org.semanticweb.HermiT.Reasoner;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.Node;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class MyHermitReasoner implements MyReasoner {

	private long reasoningTime = -1;
	private OWLReasoner reasoner = null;
	
	public MyHermitReasoner (OWLOntology ontology, InferenceType... inferenceTypes) throws ReasonerException {

		// Create the reasoner
		System.err.println("Running Hermit reasoner");
				
		// Create Hermit classifier
		this.reasoner = new Reasoner(new Configuration(), ontology);

		// Classify
		System.err.println("Classifying");
		long initTime = System.currentTimeMillis();	
		reasoner.precomputeInferences(inferenceTypes);

		// Check inconsistency
		Node<OWLClass> inconsistentClasses = reasoner.getUnsatisfiableClasses();
		if ( inconsistentClasses.getSize() > 1 ) {
			System.err.println("The ontology has unsatisfiable classes so we stop the Oquare metrics calculation");
			for ( OWLClass unsatisfiableClasses : inconsistentClasses.entities().toList()) {
				System.err.println("\tUnsatisfiable class: "+unsatisfiableClasses);
			}
			throw new ReasonerException(inconsistentClasses.entities().count()+" unsatisfiable classes were found.");
		}

		// Save the reasoning time
		this.reasoningTime = System.currentTimeMillis() - initTime;
		System.err.println("Classifying time in "+this.reasoningTime+" msec");
		
	}
	
	// GETTERS AND SETTERS
	
	public long getReasoningTime() {
		return reasoningTime;
	}
	
	public OWLReasoner getReasoner() {
		return reasoner;
	}
	
}
