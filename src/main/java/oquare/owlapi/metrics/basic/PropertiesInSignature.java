package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLProperty;

public class PropertiesInSignature {

	private DataPropertiesInSignature dps = null;
	private ObjectPropertiesInSignature ops = null;
	
	public PropertiesInSignature (OWLOntology ontology) {
		dps = new DataPropertiesInSignature(ontology);
		ops = new ObjectPropertiesInSignature(ontology);
	}
	
	// GETTERS AND SETTERS
	
	@SuppressWarnings("rawtypes")
	public Set<OWLProperty> getPs() {
		HashSet<OWLProperty> ps = new HashSet<OWLProperty>();
		ps.addAll(getDps());
		ps.addAll(getOps());
		return ps;
	}
	
	public Set<OWLDataProperty> getDps() {
		return dps.getDps();
	}
	
	public Set<OWLObjectProperty> getOps() {
		return ops.getOps();
	}
	
}
