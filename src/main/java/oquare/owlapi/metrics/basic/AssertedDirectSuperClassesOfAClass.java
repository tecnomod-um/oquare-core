package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.ClassExpressionType;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;

public class AssertedDirectSuperClassesOfAClass {

	private Set<OWLClass> adsuperc = null;
	
	public AssertedDirectSuperClassesOfAClass(OWLOntology ontology, OWLClass owlClass) {
		this.adsuperc = new HashSet<OWLClass>();
		Set<OWLClassExpression> tmpSet = owlClass.getSuperClasses(ontology);
		for ( OWLClassExpression currentExpression : tmpSet ) {
			if ( currentExpression.getClassExpressionType() == ClassExpressionType.OWL_CLASS ) {
				this.adsuperc.add(currentExpression.asOWLClass());
			}
		}
	}
	
	// GETTERS AND SETTERS
	
	public Set<OWLClass> getAdsuperc() {
		return adsuperc;
	}
	
}
