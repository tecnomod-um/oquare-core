package um.pathfinder;

import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;

import org.apache.commons.validator.routines.UrlValidator;
import org.junit.Test;
import org.neo4j.cypher.ExecutionEngine;
import org.neo4j.cypher.ExecutionResult;
import org.neo4j.graphalgo.PathFinder;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.neo4j.graphdb.Transaction;
import org.neo4j.helpers.collection.IteratorUtil;
import org.neo4j.helpers.collection.Visitor;
import org.neo4j.kernel.impl.util.StringLogger;
import org.neo4j.kernel.logging.LogMarker;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.library.resources.ResourceInJarAsFile;
import um.owlapi2neo4jgraph.Neo4jGraphedOntolgoyFactory;
import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.Test_Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.path.expanders.AscendInInferredHierachy;
import um.owlapi2neo4jgraph.relationships.expanders.OwlClassExpander_InferredSubclasses;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class Test_Paths {

	@Test
	public void test() throws Exception {
			
		String ontology = ResourceInJarAsFile.getResource(Test_Neo4jGraphedOntology.PIZZA_ONTOLOGY_RESOURCE_PATH).getPath();
		
		// Load the ontology with OWLApi
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		OWLOntology o;
		if ( UrlValidator.getInstance().isValid(ontology) ) {
			 o = manager.loadOntologyFromOntologyDocument(IRI.create(ontology));
		}
		else if ( (new File(ontology)).exists() ) {
			o = manager.loadOntologyFromOntologyDocument(new File(ontology));
		}
		else {
			throw new IllegalStateException("The ontology file format could not been recognised.");
		}		
				
		// Create the reasoner
		long iReasoningTime, fReasoningTime;
		iReasoningTime = System.currentTimeMillis();

		MyReasoner orf = MyReasonerFactory.createDefaultReasoner(ReasonerType.HERMIT, o, 
				InferenceType.CLASS_ASSERTIONS,
				InferenceType.CLASS_HIERARCHY,
				InferenceType.DATA_PROPERTY_ASSERTIONS,
				InferenceType.DATA_PROPERTY_HIERARCHY,
				InferenceType.DIFFERENT_INDIVIDUALS,
				InferenceType.DISJOINT_CLASSES,
				InferenceType.OBJECT_PROPERTY_ASSERTIONS,
				InferenceType.OBJECT_PROPERTY_HIERARCHY,
				InferenceType.SAME_INDIVIDUAL);
		fReasoningTime = System.currentTimeMillis();
		
		// Create the expander
		OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(orf.getReasoner());
		
		// Build the graph
		long iNeo4jCreationTime, fNeo4jCreationTime;
		iNeo4jCreationTime = System.currentTimeMillis();
		Neo4jGraphedOntology graph = new Neo4jGraphedOntology(o, inferredModelExpander);
		fNeo4jCreationTime = System.currentTimeMillis();
				
		// Create the path finder
		PathFinder<Path> finder = AscendInInferredHierachy.getPathFinder(58);
				
		// Obtain the nods
		Node orgClassNode = graph.getFactory().getMapIriNode().get(o.getOWLOntologyManager().getOWLDataFactory().getOWLClass(IRI.create("http://www.co-ode.org/ontologies/pizza/pizza.owl#ParmaHamTopping")));
		Node dstClassNode = graph.getFactory().getMapIriNode().get(o.getOWLOntologyManager().getOWLDataFactory().getOWLThing());
		
		// Calculate the path
		Transaction tx = null;
		try {
			long initTime = System.currentTimeMillis();
			tx = graph.getFactory().getGraphDb().beginTx();
			// Calculate the path
			Set<Path> paths = IteratorUtil.asSet(finder.findAllPaths(orgClassNode, dstClassNode));
			long endTime = System.currentTimeMillis();
			Logger.getAnonymousLogger().info("Time"+(endTime-initTime)+"msec. Number of paths: "+paths.size());
		} catch (Exception ex) {
			ex.printStackTrace();
			throw new IllegalStateException(ex.getMessage());
		}
		finally {
			tx.close();
		}
		// Use a Cypher Query
		try {
			tx = graph.getFactory().getGraphDb().beginTx();
			long initTime = System.currentTimeMillis();
			GraphDatabaseService graphDb = graph.getFactory().getGraphDb();
			String query = "";//"MATCH (k)-[e*2..2]-(l) WHERE k.uri = \""+orgClassNode.getProperty("uri")+"\" AND l.name = \""+dstClassNode.getProperty("uri")+"\" RETURN k,e,l";			
			
			query += "START startnode=node("+orgClassNode.getId()+"), group = node("+dstClassNode.getId()+")\n";
			query += "MATCH p=allShortestPaths(startnode<-[:"+Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD+"*..58]-group)\n";
			query += "RETURN p\n";
			
			query = "start a=node("+dstClassNode.getId()+"), b=node("+orgClassNode.getId()+")\n";
			query += "match p=a-[:"+Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD+"*1..58]->b\n";
			//query += "where not(a-->b)\n";
			query += "with p, relationships(p) as rcoll\n";
			query += "return p \n";//, reduce(totalTime=0, x in rcoll: totalTime + x.time) as totalTime\n";
			//query += "order by totalTime\n";
			
			ExecutionEngine e=new ExecutionEngine(graphDb, new StringLogger() {
				@Override
				public void logMessage(String arg0, Throwable arg1, boolean arg2) {
				}			
				@Override
				public void logMessage(String arg0, LogMarker arg1) {
				}
				@Override
				public void logMessage(String arg0, boolean arg1) {
				}
				@Override
				public void logLongMessage(String arg0, Visitor<LineLogger, RuntimeException> arg1, boolean arg2) {
				}
				@Override
				protected void logLine(String arg0) {
				}
				@Override
				public void flush() {	
				}
				@Override
				public void close() {
				}
				@Override
				public void addRotationListener(Runnable arg0) {
				}
			});
			Set<Path> paths = new HashSet<Path>();
			ExecutionResult rs=e.execute(query);
			scala.collection.Iterator<Object> columnAs = rs.columnAs("p");
			while(columnAs.hasNext())
			{
				Path pathObj = (Path) columnAs.next();
				paths.add(pathObj);
			/*Node n = (Node)columnAs.next();
			for (String key : n.getPropertyKeys()) {
			System.out.println("{ " + key + " : " + n.getProperty(key)+ " } ");
			}*/
			}
			long endTime = System.currentTimeMillis();
			Logger.getAnonymousLogger().info("Cypher query time: "+(endTime-initTime)+" msec.");
			Logger.getAnonymousLogger().info(rs.toString());
			Logger.getAnonymousLogger().info("NumRows"+rs.size()+" NumColumns="+rs.columns().size());
		} catch (Exception ex) {
			ex.printStackTrace();
			throw new IllegalStateException(ex.getMessage());
		}
		finally {
			tx.close();
		}
	}
	
	
	

}
