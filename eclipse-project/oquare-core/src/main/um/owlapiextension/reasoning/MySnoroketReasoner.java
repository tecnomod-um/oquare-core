package um.owlapiextension.reasoning;

import java.util.logging.Logger;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.Node;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import au.csiro.snorocket.owlapi.SnorocketReasonerFactory;

public class MySnoroketReasoner implements MyReasoner {

	private long reasoningTime = -1;
	private OWLReasoner reasoner = null;

	public MySnoroketReasoner (OWLOntology ontology, InferenceType... inferenceTypes) throws ReasonerException {

		// Create the reasoner
		Logger.getAnonymousLogger().info("Running Snorocket reasoner");

		// Create Snorocket classifier		
		SnorocketReasonerFactory srf = new SnorocketReasonerFactory();
		reasoner = srf.createNonBufferingReasoner(ontology);

		// Classify
		Logger.getAnonymousLogger().info("Classifying");
		long initTime = System.currentTimeMillis();
		reasoner.precomputeInferences(inferenceTypes);

		// Check inconsistency
		Node<OWLClass> inconsistentClasses = reasoner.getUnsatisfiableClasses();
		if ( inconsistentClasses.getSize() > 1 ) {
			Logger.getAnonymousLogger().severe("The ontology has unsatisfiable classes so we stop the Oquare metrics calculation");
			for ( OWLClass unsatisfiableClasses : inconsistentClasses.getEntities()) {
				Logger.getAnonymousLogger().severe("\t"+unsatisfiableClasses);
			}
			throw new ReasonerException(inconsistentClasses.getEntities().size()+" unsatisfiable classes were found.");
		}

		// Save the reasoning time
		this.reasoningTime = System.currentTimeMillis() - initTime;
		
		Logger.getAnonymousLogger().info("Classifying time in "+this.reasoningTime+" msec");
		
	}

	// GETTERS AND SETTERS

	public long getReasoningTime() {
		return reasoningTime;
	}

	public OWLReasoner getReasoner() {
		return reasoner;
	}
	
}