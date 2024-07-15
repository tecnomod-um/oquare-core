package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.semanticweb.owlapi.model.OWLAnnotation;
import org.semanticweb.owlapi.model.OWLAnnotationProperty;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.search.EntitySearcher;
import org.semanticweb.owlapi.vocab.OWLRDFVocabulary;

public class LabelsAndCommentsInSignature {

	private Set<OWLAnnotation> ls = null;
	private Set<OWLAnnotation> cs = null;

	public LabelsAndCommentsInSignature(OWLOntology ontology, ClassesInSignature clsInSignature) {

		// Initialize both sets
		ls = new HashSet<OWLAnnotation>();
		cs = new HashSet<OWLAnnotation>();
		
		// Retrieve the annotations from the ontologies
		OWLDataFactory df;
		df = ontology.getOWLOntologyManager().getOWLDataFactory();

		OWLAnnotationProperty labelType;
		labelType = df.getOWLAnnotationProperty(OWLRDFVocabulary.RDFS_LABEL.getIRI());

		OWLAnnotationProperty commentType;
		commentType = df.getOWLAnnotationProperty(OWLRDFVocabulary.RDFS_COMMENT.getIRI());

		for (OWLClass oc : clsInSignature.getOcs()) {
			ls.addAll(EntitySearcher.getAnnotations(oc.getIRI(), ontology, labelType).collect(Collectors.toSet()));
			cs.addAll(EntitySearcher.getAnnotations(oc.getIRI(), ontology, commentType).collect(Collectors.toSet()));
		}

	}

	// GETTERS AND SETTERS
	
	public Set<OWLAnnotation> getLs() {
		return ls;
	}
	
	public Set<OWLAnnotation> getCs() {
		return cs;
	}

}
