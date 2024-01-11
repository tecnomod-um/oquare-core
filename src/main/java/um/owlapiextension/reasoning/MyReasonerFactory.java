package um.owlapiextension.reasoning;

import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;

public class MyReasonerFactory {

	public static enum ReasonerType {
		HERMIT, ELK
	}
	
	public static MyReasoner createDefaultReasoner (ReasonerType reasonerType, OWLOntology ontology, InferenceType... inferenceTypes ) throws ReasonerException {
		MyReasoner reasoner = null;
		switch (reasonerType) {
		case HERMIT:
			reasoner = new MyHermitReasoner(ontology, inferenceTypes);	
			break;
		case ELK:
			reasoner = new MyElkReasoner(ontology, inferenceTypes);
			break;
		default:
			break;
		}
		return reasoner;
	}
	
}
