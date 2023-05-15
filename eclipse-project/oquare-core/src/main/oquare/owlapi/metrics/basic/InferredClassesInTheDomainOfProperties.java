package oquare.owlapi.metrics.basic;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.MultiMap;

public class InferredClassesInTheDomainOfProperties {

	@SuppressWarnings("rawtypes")
	private MultiMap<OWLProperty, OWLClass> propDom; 
	
	@SuppressWarnings("rawtypes")
	public InferredClassesInTheDomainOfProperties(OWLOntology ontology, OWLReasoner reasoner, PropertiesInSignature pis) {
		this.propDom = new MultiMap<OWLProperty, OWLClass>();
		for ( OWLProperty p : pis.getPs() ) {
			InferredClassesInTheDomainOfAProperty domain = new InferredClassesInTheDomainOfAProperty(ontology, reasoner, p);
			propDom.putAll(p, domain.getDcs());
		}
	}
	
	// GETTERS AND SETTERS
	
	@SuppressWarnings("rawtypes")
	public MultiMap<OWLProperty, OWLClass> getPropDom() {
		return propDom;
	}

}
