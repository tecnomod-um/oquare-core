package oquare.owlapi.metrics.basic;

import java.util.LinkedList;

import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.semanticweb.owlapi.model.OWLClass;

import um.owlapi2neo4jgraph.Neo4jGraphedOntology;

public class InferredMaxDepthOfOntologyClasses {

	private Neo4jGraphedOntology graph;
	private Path deepestPath = null;

	public InferredMaxDepthOfOntologyClasses(Neo4jGraphedOntology graph, InferredPathsFromLeavesToThing paths) {
		this.graph = graph;
		this.deepestPath = paths.getDeepestPath();
	}
	
	// GETTERS AND SETTERS
	
	public LinkedList<OWLClass> getDeepestPath() {
		LinkedList<OWLClass> result = new LinkedList<OWLClass>();
		for ( Node currentNode : deepestPath.nodes() ) {
			result.add(this.graph.getFactory().getMapNodeIri().get(currentNode));
		}
		return result;
	}
	
}
