package um.owlapiextension.reasoning;

import org.semanticweb.owlapi.reasoner.OWLReasoner;

public interface MyReasoner {

	public long getReasoningTime ();
	public OWLReasoner getReasoner ();
	
}
