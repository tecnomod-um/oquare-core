package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.search.EntitySearcher;

public class InferredClassesInTheDomainOfAProperty {

	private Set<OWLClass> dcs; 
	
	public InferredClassesInTheDomainOfAProperty(OWLOntology ontology, OWLReasoner reasoner, OWLProperty property) {
		dcs = new HashSet<OWLClass>();
		Set<OWLClass> domain = null;
		if ( reasoner.toString().toLowerCase().contains("elk") ) {
			domain = new HashSet<OWLClass>();
			Set<OWLClassExpression> domains = new HashSet<>();
			if (property instanceof OWLDataProperty) {
				domains = EntitySearcher.getDomains((OWLDataProperty) property, ontology).collect(Collectors.toSet());
			} else if (property instanceof OWLObjectProperty) {
				domains = EntitySearcher.getDomains((OWLObjectProperty) property, ontology).collect(Collectors.toSet());
			}
			
			for ( OWLClassExpression exp : domains) {
				if ( exp.isClassExpressionLiteral() ) {
					domain.add((OWLClass) exp);
				}
				domain.addAll(reasoner.getSubClasses(exp, false).entities().collect(Collectors.toSet()));
			}
		}
		else {
			if ( property instanceof OWLObjectProperty ) {
				domain = reasoner.getObjectPropertyDomains((OWLObjectProperty)property, true).entities().collect(Collectors.toSet());
			}
			else if  ( property instanceof OWLDataProperty ) {
				domain = reasoner.getDataPropertyDomains((OWLDataProperty)property, true).entities().collect(Collectors.toSet());
			}
		}
		if ( ( domain.size() == 1 ) && (domain.iterator().next().isOWLThing() ) )  {
			dcs.addAll(ontology.classesInSignature().collect(Collectors.toSet()));
		}
		else {
			for ( OWLClass oc : domain ) {
				dcs.add((OWLClass)oc);
				dcs.addAll(reasoner.getSubClasses((OWLClass)oc, false).entities().collect(Collectors.toSet()));
			}
		}
		// Remove thing and nothing
		Iterator<OWLClass> it = dcs.iterator();
		while ( it.hasNext() ) {
			OWLClass currentClass = it.next(); 
			if (currentClass.isOWLNothing()) {
				it.remove();
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getDcs() {
		return dcs;
	}

}
