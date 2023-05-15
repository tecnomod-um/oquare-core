package oquare.owlapi.metrics.basic;

import java.util.HashSet;
import java.util.Set;

import org.neo4j.cypher.ExecutionEngine;
import org.neo4j.cypher.ExecutionResult;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.neo4j.graphdb.Transaction;
import org.neo4j.helpers.collection.Visitor;
import org.neo4j.kernel.impl.util.StringLogger;
import org.neo4j.kernel.logging.LogMarker;

import um.owlapi2neo4jgraph.Neo4jGraphedOntolgoyFactory;

public class InferredAscendingPathsBetweenTwoClasses {

	private Set<Path> paths; 
	
	public InferredAscendingPathsBetweenTwoClasses (Neo4jGraphedOntolgoyFactory graph, Node orgClassNode, Node dstClassNode, Integer maxDepth) {
				
		// Create the path finder
		//PathFinder<Path> finder = AscendInInferredHierachy.getPathFinder(maxDepth);
		
		//int numPathsFinder, numNodesFinder, numPathsCypher, numNodesCypher;
		
		// Calculate the path
		//Transaction tx1 = null;
		//try {
		//	tx1 = graph.getGraphDb().beginTx();
		//	long initTime = System.currentTimeMillis();
		//	// Calculate the path
		//	Set<Path> myOldPaths = IteratorUtil.asSet(finder.findAllPaths(orgClassNode, dstClassNode));
		//	long endTime = System.currentTimeMillis();
		//	Logger.getAnonymousLogger().info("FINDER UTILS: Query time: "+(endTime-initTime)+" msec.");
		//	Logger.getAnonymousLogger().info("FINDER UTILS: NumPaths: "+myOldPaths.size());
		//	numPathsFinder = myOldPaths.size();
		//	numNodesFinder = getTotalNumNodes(myOldPaths);
		//	Logger.getAnonymousLogger().info("FINDER UTILS: NumNodes: "+numNodesFinder);
		//} catch (Exception ex) {
		//	ex.printStackTrace();
		//	throw new IllegalStateException(ex.getMessage());
		//}
		//finally {
		//	tx1.close();
		//}
		// Use a Cypher Query
		Transaction tx2 = null;
		try {
			tx2 = graph.getGraphDb().beginTx();
			//long initTime = System.currentTimeMillis();
			GraphDatabaseService graphDb = graph.getGraphDb();
			String query = "";			
			//query += "START startnode=node("+orgClassNode.getId()+"), group = node("+dstClassNode.getId()+")\n";
			//query += "MATCH p=allShortestPaths(startnode<-[:"+Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD+"*.."+maxDepth+"]-group)\n";
			//query += "RETURN p\n";
			query = "START a=node("+dstClassNode.getId()+"), b=node("+orgClassNode.getId()+")\n";
			query += "MATCH p=a-[:"+Neo4jGraphedOntolgoyFactory.RelTypes.INFERRED_CHILD+"*1.."+maxDepth+"]->b\n";
			//query += "where not(a-->b)\n";
			query += "with p, relationships(p) as rcoll\n";
			query += "RETURN p \n";//, reduce(totalTime=0, x in rcoll: totalTime + x.time) as totalTime\n";
			//query += "order by totalTime\n";
			ExecutionEngine e=new ExecutionEngine(graphDb, new MyStringLogger());			
			ExecutionResult rs=e.execute(query);
			paths = new HashSet<Path>();
			scala.collection.Iterator<Object> columnAs = rs.columnAs("p");
			while(columnAs.hasNext())
			{
				paths.add((Path) columnAs.next());
			}
			//long endTime = System.currentTimeMillis();
			//Logger.getAnonymousLogger().info("CYPHER: Query time: "+(endTime-initTime)+" msec.");
			//Logger.getAnonymousLogger().info("CYPHER: NumPaths: "+paths.size());
			//numPathsCypher = paths.size();
			//numNodesCypher = getTotalNumNodes(paths);
			//Logger.getAnonymousLogger().info("CYPHER: NumNodes: "+numNodesCypher);
		} catch (Exception ex) {
			ex.printStackTrace();
			throw new IllegalStateException(ex.getMessage());
		}
		finally {
			tx2.close();
		}
		
		//if ( numPathsFinder != numPathsCypher ) {
		//	Logger.getAnonymousLogger().info("numPathsFinder and numPathsCypher !=");
		//	System.exit(-1);
		//}
		//if ( numNodesFinder != numNodesCypher ) {
		//	Logger.getAnonymousLogger().info("numNodesFinder and numNodesCypher !=");
		//	System.exit(-1);
		//}
		
	}
	
	// GETTERS AND SETTERS
	
	public Set<Path> getPaths() {
		return paths;
	}
	
	// AUXILIARY FUNCTIONS
	
	public int getTotalNumNodes(Set<Path> paths) {
		int counter = 0;
		for ( Path path : paths ) {
			counter += path.length();
		}
		return counter;
	}
	
	
}

class MyStringLogger extends StringLogger {

	@Override
	public void addRotationListener(Runnable arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void flush() {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void logLine(String arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logLongMessage(String arg0,
			Visitor<LineLogger, RuntimeException> arg1, boolean arg2) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logMessage(String arg0, boolean arg1) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logMessage(String arg0, LogMarker arg1) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logMessage(String arg0, Throwable arg1, boolean arg2) {
		// TODO Auto-generated method stub
		
	}
	
}
