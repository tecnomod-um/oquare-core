package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.semanticweb.owlapi.model.ClassExpressionType;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.search.EntitySearcher;

public class AssertedDirectSubClassesOfAClass {

	private Set<OWLClass> asoac = null;
	
	public AssertedDirectSubClassesOfAClass(OWLOntology ontology, OWLClass owlClass) {
		this.asoac = new HashSet<OWLClass>();
		Set<OWLClassExpression> tmpSet = EntitySearcher.getSubClasses(owlClass, ontology).collect(Collectors.toSet());
		for ( OWLClassExpression currentExpression : tmpSet ) {
			if ( currentExpression.getClassExpressionType() == ClassExpressionType.OWL_CLASS ) {
				this.asoac.add(currentExpression.asOWLClass());
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getAsoac() {
		return asoac;
	}
	
}
