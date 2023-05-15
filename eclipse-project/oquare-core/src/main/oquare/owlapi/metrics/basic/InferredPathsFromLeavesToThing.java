package oquare.owlapi.metrics.basic;

import java.util.Set;
import java.util.logging.Logger;

import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Path;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.util.MultiMap;

import um.owlapi2neo4jgraph.Neo4jGraphedOntolgoyFactory;

public class InferredPathsFromLeavesToThing {
	
	public static final int LOGGER_INFO_INTERVAL = 1000;
	public static final int MAX_LEAVES_TO_STORE_PATH_INFORMATION = 2000;
	
	private MultiMap<OWLClass, Path> mapPathsFromLeaf2Thing = null;
	
	private int aggregatedOfPathLength = 0;
	private int numberOfPaths = 0;
	private Path deepestPath = null;
	
	public InferredPathsFromLeavesToThing (Neo4jGraphedOntolgoyFactory graph, OWLOntology ontology, Set<OWLClass> leafClasses, Integer maxDepth) {
			
		// Retrieve the node equivalent to Thing
		OWLClass thing = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLThing();
		Node thingNode = graph.getNode(thing);
		
		// Retrieve the paths from leaf classes to Thing
		int count = 1;
		if ( leafClasses.size() <= MAX_LEAVES_TO_STORE_PATH_INFORMATION ) {
			mapPathsFromLeaf2Thing = new MultiMap<OWLClass, Path>();	
		}
		long iTime = System.currentTimeMillis(), fTime = System.currentTimeMillis();
		System.out.print("["+count+"/"+leafClasses.size()+"]"+" Searching paths from leaves (maxDepth="+maxDepth+")...");
		for ( OWLClass leafClass : leafClasses ) {			
			Node leafClassNode = graph.getNode(leafClass);
			// Reasoners like ELK do not include all the nodes
			if ( leafClassNode != null ) {  
				InferredAscendingPathsBetweenTwoClasses aiih;
				aiih = new InferredAscendingPathsBetweenTwoClasses(graph, leafClassNode, thingNode, maxDepth);
				if ( mapPathsFromLeaf2Thing != null ) {
					mapPathsFromLeaf2Thing.putAll(leafClass, aiih.getPaths());
				}
				// Increment paths variables
				if ( aiih.getPaths().size() != 0 ) {
					numberOfPaths += aiih.getPaths().size();
					for ( Path currentPath : aiih.getPaths() ) {
						aggregatedOfPathLength += currentPath.length();
						if ( ( deepestPath == null ) || (deepestPath.length() < currentPath.length() ) ) {
							deepestPath = currentPath;
						}
					}
				}
			}
			
			if ( ( count % LOGGER_INFO_INTERVAL ) == 0 ) {
				fTime = System.currentTimeMillis();
				System.out.print("Last "+LOGGER_INFO_INTERVAL+" leaves path seaches finished in "+(fTime-iTime)+" msec. NumberOfPaths: "+numberOfPaths+", AggregatedOfPathLength: "+aggregatedOfPathLength);
				// Memory information
				double freeMem = (Double.valueOf(Runtime.getRuntime().freeMemory())/Double.valueOf(Runtime.getRuntime().maxMemory()))*100.;
				System.out.print("Free mem./Max. mem.: "+freeMem/*+"% (from "+freeMem1+")"*/);
				iTime = System.currentTimeMillis();
			}
			count++;
		}
		
	}
	
	// GETTERS AND SETTERS
	
	public MultiMap<OWLClass, Path> getMapPathsFromLeaf2Thing() {
		return mapPathsFromLeaf2Thing;
	}
	
	public int getAggregatedOfPathLength() {
		return aggregatedOfPathLength;
	}
	
	public int getNumberOfPaths() {
		return numberOfPaths;
	}
	
	public Path getDeepestPath() {
		return deepestPath;
	}

}
