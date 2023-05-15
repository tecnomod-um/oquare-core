package um.owlapi2neo4jgraph.relationships.expanders;

import java.util.HashSet;

import org.neo4j.graphdb.Node;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.reasoner.NodeSet;
import org.semanticweb.owlapi.reasoner.OWLReasoner;

import um.owlapi2neo4jgraph.Neo4jGraphedOntolgoyFactory;

public class OwlClassExpander_InferredSubclasses implements OwlClassExpander {
	
	private OWLReasoner owlReasoner;
	private HashSet<Node> opened;
	
	public OwlClassExpander_InferredSubclasses(OWLReasoner reasoner) {
		this.owlReasoner = reasoner;
		this.opened  = new HashSet<Node>();
	}
	
	@Override
	public void expand(Neo4jGraphedOntolgoyFactory factory, OWLClass owlClass) {
		// Obtain the original node
		Node orgNode = factory.createNode(owlClass);		
		
		if ( ! opened.contains(orgNode) ) {
			opened.add(orgNode);
			//Logger.getAnonymousLogger().info("Expanding node "+opened.size()+" ("+owlClass+")...");
			
			// Obtain the subclasses
			NodeSet<OWLClass> subClasses = owlReasoner.getSubClasses(owlClass, true);

			// Create a relationship
			//int relationshipsCounter = 0;
			for ( OWLClass currentSubClass : subClasses.getFlattened() ) {
			
				// Retrieve the dst node or to create it if it does not exist
				Node dstNode = factory.createNode(currentSubClass);

				// Create the relationships
				factory.createRelationship(orgNode, dstNode, Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD);
				//relationshipsCounter++;
			
				// Expand the children
				expand(factory, currentSubClass);
			}
			//Logger.getAnonymousLogger().info("Node "+owlClass+" expanded ("+relationshipsCounter+" relationships created)");
		}
		
	}

}
