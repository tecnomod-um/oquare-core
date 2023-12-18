package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredAttributesOfAClass {

	@SuppressWarnings("rawtypes")
	private Set<OWLProperty> atts; 
	
	@SuppressWarnings("rawtypes")
	public InferredAttributesOfAClass(OWLOntology ontology, OWLReasoner reasoner, OWLClass owlClass, InferredClassesInTheDomainOfProperties domains) {
		this.atts = new HashSet<OWLProperty>();
		for ( OWLProperty p : domains.getPropDom().keySet() ) {
			// Check if the class is in the domain of the property
			if ( domains.getPropDom().get(p).contains(owlClass)) {
				this.atts.add(p);
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	@SuppressWarnings("rawtypes")
	public Set<OWLProperty> getAtts() {
		return atts;	
	}

}
