package um.owlapi2neo4jgraph;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.Iterator;

import org.junit.Test;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Relationship;
import org.neo4j.graphdb.Transaction;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import um.library.resources.ResourceInJarAsFile;

public class Test_Neo4jGraphedOntology {

	public static final String PIZZA_ONTOLOGY_RESOURCE_PATH = "resources/pizza_consistent.owl";
	
	@Test
	public void test() throws OWLOntologyCreationException {
		
		// Create the factory
		Neo4jGraphedOntolgoyFactory factory = new Neo4jGraphedOntolgoyFactory();
		
		// Obtain the ontology
		OWLOntology pizzaOntology = getPizzaOntology();
		
		// Create nodes
		Integer counter = 1;
		for ( OWLClass owlClass : pizzaOntology.getClassesInSignature() ) {
			Node node = factory.createNode(owlClass);
			System.out.println(node+" "+node.getId());
			assertTrue(factory.getNumberOfNodes() == counter);
			counter++;
		}
		
		// Create a relationship
		Iterator<OWLClass> itPizzaClasses = pizzaOntology.getClassesInSignature().iterator();
		OWLClass orgClass = itPizzaClasses.next();
		OWLClass dstClass = itPizzaClasses.next();
		Node orgClassNode = factory.getNode(orgClass);
		Node dstClassNode = factory.getNode(dstClass);
		factory.createRelationship(orgClassNode, dstClassNode, Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD);
		Transaction tx = null;
		try {
			tx = factory.getGraphDb().beginTx();
			Iterable<Relationship> itRelationships = orgClassNode.getRelationships();
			Integer relationshipsCount = 0;
			for ( Relationship currentRelationship : itRelationships ) {
				relationshipsCount++;
			}
			assertTrue(relationshipsCount == 1);
		} catch (Exception ex) {
			throw new IllegalStateException(ex);
		}
		finally {
			if ( tx != null ) tx.close();
		}
		assertTrue(factory.getNumberOfRelationships() == 1);
		
	}
	
	public static OWLOntology getPizzaOntology () throws OWLOntologyCreationException {
		// Load the file from the resources
		File pizzaOntology = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_RESOURCE_PATH);
		
		// Load the ontology with OWLApi
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		return manager.loadOntologyFromOntologyDocument(pizzaOntology);
	}

	
}
