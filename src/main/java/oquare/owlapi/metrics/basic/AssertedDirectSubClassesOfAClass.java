package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.ClassExpressionType;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;

public class AssertedDirectSubClassesOfAClass {

	private Set<OWLClass> asoac = null;
	
	public AssertedDirectSubClassesOfAClass(OWLOntology ontology, OWLClass owlClass) {
		this.asoac = new HashSet<OWLClass>();
		Set<OWLClassExpression> tmpSet = owlClass.getSubClasses(ontology);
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
