package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.semanticweb.owlapi.model.ClassExpressionType;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.search.EntitySearcher;

public class AssertedDirectSuperClassesOfAClass {

	private Set<OWLClass> adsuperc = null;
	
	public AssertedDirectSuperClassesOfAClass(OWLOntology ontology, OWLClass owlClass) {
		this.adsuperc = new HashSet<OWLClass>();
		Stream<OWLOntology> ontologyAndImports = Stream.concat(ontology.imports(), Stream.of(ontology));
		
		Set<OWLClassExpression> tmpSet = EntitySearcher.getSuperClasses(owlClass, ontologyAndImports).collect(Collectors.toSet());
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
