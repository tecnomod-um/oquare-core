package oquare.owlapi.metrics.basic;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;

public class AssertedMaxDepthOfOntologyClasses {

	private List<OWLClass> deepestPath = null;
	private List<List<OWLClass>> cycles = null;

	public AssertedMaxDepthOfOntologyClasses(OWLOntology ontology, Set<OWLClass> leaves) {
		
		List<OWLClass> currentPath = new LinkedList<OWLClass>();
		
		cycles = new LinkedList<List<OWLClass>>();
		
		for ( OWLClass currentLeaf : leaves ) {
			currentPath.add(currentLeaf);
			expand(ontology, currentLeaf, currentPath);			
			currentPath.remove(currentPath.size()-1);
		}

	}
	
	private void expand (OWLOntology ontology, OWLClass currentClass, List<OWLClass> currentPath ) {
			
		AssertedDirectSuperClassesOfAClass adscoac = new AssertedDirectSuperClassesOfAClass(ontology, currentClass);
		
		// BASE CASE
		if ( adscoac.getAdsuperc().size() == 0 ) {
			if ( ( deepestPath == null ) || ( currentPath.size() > deepestPath.size() ) ) {
				deepestPath = new LinkedList<OWLClass>();
				deepestPath.addAll(currentPath);
			}
		}
		
		// RECURSIVE CASE
		for ( OWLClass currentAncestor : adscoac.getAdsuperc() ) {
			// Check if there is a cycle
			if ( ! currentPath.contains(currentAncestor) ) {
				currentPath.add(currentAncestor);
				expand(ontology, currentAncestor, currentPath);
				currentPath.remove(currentPath.size()-1);	
			}
			else {
				// Copio el camino que ha producido el ciclo
				List<OWLClass> pathWithCycles = new LinkedList<OWLClass>();
				for ( OWLClass owlClass : currentPath ) {
					pathWithCycles.add(owlClass);
				}
				cycles.add(pathWithCycles);
			}
		}		
	}
	
	
	// GETTERS AND SETTERS

	public List<OWLClass> getDeepestPath() {
		return deepestPath;
	}
	
	public List<List<OWLClass>> getCycles() {
		return cycles;
	}
	
}
