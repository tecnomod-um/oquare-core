package um.owlapiextension.reasoning;

import java.util.logging.Logger;

import org.semanticweb.elk.owlapi.ElkReasonerConfiguration;
import org.semanticweb.elk.owlapi.ElkReasonerFactory;
import org.semanticweb.elk.reasoner.config.ReasonerConfiguration;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;
import org.semanticweb.owlapi.reasoner.Node;
import org.semanticweb.owlapi.reasoner.NullReasonerProgressMonitor;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.reasoner.OWLReasonerConfiguration;
import org.semanticweb.owlapi.reasoner.OWLReasonerFactory;

public class MyElkReasoner implements MyReasoner {

	private long reasoningTime = -1;
	private OWLReasoner reasoner = null;
	
	public MyElkReasoner (OWLOntology ontology, InferenceType... inferenceTypes) throws ReasonerException {
		// Create the reasoner
		System.err.println("Running Elk reasoner");
				
		// Create an ELK reasoner.
		OWLReasonerFactory reasonerFactory = new ElkReasonerFactory();
		
		/* Configure Elk */
		ReasonerConfiguration eConfig = ReasonerConfiguration.getConfiguration();
		eConfig.setParameter(ReasonerConfiguration.NUM_OF_WORKING_THREADS, "2");
		eConfig.setParameter(ReasonerConfiguration.INCREMENTAL_MODE_ALLOWED, "true");
		//eConfig.setParameter(ReasonerConfiguration.INCREMENTAL_TAXONOMY, "true"); // This option does not appear in modern elk library.
		
		/* OWLAPI Reasoner config, no progress monitor */ 
		OWLReasonerConfiguration rConfig = new ElkReasonerConfiguration(ElkReasonerConfiguration.getDefaultOwlReasonerConfiguration(new NullReasonerProgressMonitor()), eConfig);
		reasoner = reasonerFactory.createReasoner(ontology, rConfig);
		
		// Classify
		System.err.println("Classifying");
		long initTime = System.currentTimeMillis();
		reasoner.precomputeInferences(inferenceTypes);
		
		// Check inconsistency
		Node<OWLClass> inconsistentClasses = reasoner.getUnsatisfiableClasses();
		if ( inconsistentClasses.getSize() > 1 ) {
			System.err.println("The ontology has unsatisfiable classes so we stop the Oquare metrics calculation");
			for ( OWLClass unsatisfiableClasses : inconsistentClasses.getEntities()) {
				System.err.println("\t"+unsatisfiableClasses);
			}
			throw new ReasonerException(inconsistentClasses.getEntities().size()+" unsatisfiable classes were found.");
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
