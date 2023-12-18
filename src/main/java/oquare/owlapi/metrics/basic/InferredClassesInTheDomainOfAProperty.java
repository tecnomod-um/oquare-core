package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLProperty;
import org.semanticweb.owlapi.reasoner.NodeSet;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

public class InferredClassesInTheDomainOfAProperty {

	private Set<OWLClass> dcs; 
	
	@SuppressWarnings("unchecked")
	public InferredClassesInTheDomainOfAProperty(OWLOntology ontology, OWLReasoner reasoner, @SuppressWarnings("rawtypes") OWLProperty property) {
		dcs = new HashSet<OWLClass>();
		Set<OWLClass> domain = null;
		if ( reasoner.toString().toLowerCase().contains("elk") ) {
			domain = new HashSet<OWLClass>();
			Set<OWLClassExpression> domains = property.getDomains(ontology);
			for ( OWLClassExpression exp : domains) {
				if ( exp.isClassExpressionLiteral() ) {
					domain.add((OWLClass) exp);
				}
				domain.addAll(reasoner.getSubClasses(exp, false).getFlattened());
			}
		}
		else {
			if ( property instanceof OWLObjectProperty ) {
				domain = reasoner.getObjectPropertyDomains((OWLObjectProperty)property, true).getFlattened();
			}
			else if  ( property instanceof OWLDataProperty ) {
				domain = reasoner.getDataPropertyDomains((OWLDataProperty)property, true).getFlattened();			
			}
		}
		if ( ( domain.size() == 1 ) && (domain.iterator().next().isOWLThing() ) )  {
			dcs.addAll(ontology.getClassesInSignature());
		}
		else {
			for ( OWLClass oc : domain ) {
				dcs.add((OWLClass)oc);
				dcs.addAll(reasoner.getSubClasses((OWLClass)oc, false).getFlattened());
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
