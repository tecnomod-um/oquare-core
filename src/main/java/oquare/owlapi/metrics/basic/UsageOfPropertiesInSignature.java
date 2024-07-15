package oquare.owlapi.metrics.basic;

import java.util.stream.Collectors;

import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.search.EntitySearcher;

import um.owlapi.utils.MultiMap;


public class UsageOfPropertiesInSignature {

	private MultiMap<OWLObjectProperty, OWLAxiom> opum;
	private MultiMap<OWLDataProperty, OWLAxiom> dpum;
	
	public UsageOfPropertiesInSignature (OWLOntology ontology, PropertiesInSignature pis) {
		
		// Create both maps
		opum = new MultiMap<OWLObjectProperty, OWLAxiom>();
		dpum = new MultiMap<OWLDataProperty, OWLAxiom>();
		
		// Calculate the usage of object properties
		for ( OWLObjectProperty op : pis.getOps() ) {
			opum.putAll(op, EntitySearcher.getReferencingAxioms(op, ontology).collect(Collectors.toSet()));
		}
		
		// Calculate the usage of object properties
		for ( OWLDataProperty op : pis.getDps() ) {
			dpum.putAll(op, EntitySearcher.getReferencingAxioms(op, ontology).collect(Collectors.toSet()));
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLObjectProperty, OWLAxiom> getOpum() {
		return opum;
	}
	
	public MultiMap<OWLDataProperty, OWLAxiom> getDpum() {
		return dpum;
	}
	
	public int getObjectPropertyUsage () {
		int value = 0;
		for ( OWLObjectProperty key : getOpum().keySet() ) {
			value += getOpum().get(key).size();
		}
		return value;
	}
	
	public int getDataPropertyUsage () {
		int value = 0;
		for ( OWLDataProperty key : getDpum().keySet() ) {
			value += getDpum().get(key).size();
		}
		return value;
	}
	
}
