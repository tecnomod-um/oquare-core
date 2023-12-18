package um.owlapi2neo4jgraph;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

import org.neo4j.graphdb.DynamicLabel;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Label;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Relationship;
import org.neo4j.graphdb.RelationshipType;
import org.neo4j.graphdb.Transaction;
import org.neo4j.graphdb.factory.GraphDatabaseFactory;
import org.neo4j.graphdb.index.IndexManager;
import org.semanticweb.owlapi.model.OWLClass;

public class Neo4jGraphedOntolgoyFactory {

	private final GraphDatabaseService graphDb;
	private final HashMap<OWLClass, Node> mapIriNode;
	private final HashMap<Node, OWLClass> mapNodeIri;

	public Neo4jGraphedOntolgoyFactory() {	
		try {
			// Create a tmp file to save the database
			File tmpDir = File.createTempFile("neo4j", ".db");
			tmpDir.delete();
			tmpDir.mkdir();
			// Create the GraphDatabase object
			graphDb = new GraphDatabaseFactory().newEmbeddedDatabase(tmpDir.getAbsolutePath());
			// Create a unique constraint
			try ( Transaction tx = graphDb.beginTx() )
			{
				// SOURCE: http://neo4j.com/docs/stable/tutorials-java-embedded-unique-nodes.html
				graphDb.schema().constraintFor( DynamicLabel.label( "Class" ) ).assertPropertyIsUnique( "uri" ).create();
				tx.success();
			}
			// Obtain the index manager and create the indexes
			//try ( Transaction tx = graphDb.beginTx() )
			//{
			//	// SOURCE: http://neo4j.com/docs/stable/tutorials-java-embedded-new-index.html
			//    graphDb.schema().indexFor( DynamicLabel.label( "Class" ) ).on( "uri" ).create();
			//    tx.success();
			//}
			// Create the map between classes and node ids
			this.mapIriNode = new HashMap<OWLClass, Node>();
			this.mapNodeIri = new HashMap<Node, OWLClass>();
		} catch (IOException ex) {
			throw new IllegalStateException(ex.getMessage());
		}
	}

	// METHODS NODES OPERATIONS

	public Node createNode(OWLClass owlClass) {
		final String LABEL_NODE = "Class";
		// Check that the node does not exist
		Node node = getNode(owlClass);
		if ( node == null ) {
			Transaction tx = null;
			try {
				tx = graphDb.beginTx();
				Label l = DynamicLabel.label(LABEL_NODE);
				node = graphDb.createNode(l);
				node.setProperty("uri", owlClass.getIRI().toURI().toString());
				mapIriNode.put(owlClass, node);
				mapNodeIri.put(node, owlClass);
				//if ( ! graphDbIndex.existsForNodes( LABEL_NODE ) ) {
				//	// OPTION 1: http://neo4j.com/docs/stable/indexing-create.html
				//	graphDbIndex.forNodes(LABEL_NODE);
				//}
				tx.success();
				return node;
			} catch (Exception ex) {
				throw new IllegalStateException(ex);
			}
			finally {
				if ( tx != null ) tx.close();
			}
		}
		return node;
	}

	public Node getNode(OWLClass owlClass) {
		Node node = mapIriNode.get(owlClass);
		if (node != null) {
			Transaction tx = null;
			try {
				tx = graphDb.beginTx();
				return this.graphDb.getNodeById(node.getId());
			} catch (Exception ex) {
				throw new IllegalStateException(ex);
			}
			finally {
				if ( tx != null ) tx.close();
			}
		}
		return null;
	}

	public Integer getNumberOfNodes () {
		Transaction tx = null;
		try {
			tx = graphDb.beginTx();
			Integer numberOfNodes = 0;
			Iterable<Node> iterable = this.graphDb.getAllNodes();
			for ( Node n : iterable ) {
				numberOfNodes++;
			}
			return numberOfNodes;
		} catch (Exception ex) {
			throw new IllegalStateException(ex);
		}
		finally {
			if (tx != null) tx.close();
		}
	}
	
	// METHODS RELATIONSHIPS OPERATIONS

	public static enum RelTypes implements RelationshipType {
		INFERRED_CHILD
	}

	public void createRelationship(Node orgNode, Node dstNode, RelTypes type) {
		Transaction tx = null;
		try {
			tx = graphDb.beginTx();
			IndexManager index = graphDb.index();
			if ( ! index.existsForNodes( Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD.toString() ) ) {
				index.forRelationships( Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD.toString());
			}
			orgNode.createRelationshipTo(dstNode, type);
			tx.success();
		} catch (Exception ex) {
			throw new IllegalStateException(ex);
		}
		finally {
			if ( tx != null ) tx.close();
		}
	}
	
	public Integer getNumberOfRelationships () {
		
		HashSet<Relationship> relationshipsSet = new HashSet<Relationship>();
		
		Transaction tx = null;
		try {
			tx = graphDb.beginTx();
			Iterable<Node> itNodes = getGraphDb().getAllNodes();
			for ( Node currentNode : itNodes ) {
				Iterable<Relationship> itRelationship = currentNode.getRelationships();
				for ( Relationship currentRelationship : itRelationship ) {
					relationshipsSet.add(currentRelationship);
				}
			}
			return relationshipsSet.size();
		} catch (Exception ex) {
			throw new IllegalStateException(ex);
		}
		finally {
			if ( tx != null ) tx.close();
		}
	}
	
	public void shutdownDB() {
		graphDb.shutdown();
	}
	
	// GETTERS AND SETTERS
	
	public GraphDatabaseService getGraphDb() {
		return graphDb;
	}
	
	public HashMap<OWLClass, Node> getMapIriNode() {
		return mapIriNode;
	}
	
	public HashMap<Node, OWLClass> getMapNodeIri() {
		return mapNodeIri;
	}
	
}
