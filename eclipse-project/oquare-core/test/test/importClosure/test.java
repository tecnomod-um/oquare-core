package importClosure;

import java.net.URI;
import java.util.Collection;
import java.util.Set;

import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSubClasses;
import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSuperClasses;
import oquare.owlapi.metrics.basic.AggregatedOfInferredDirectSuperClassesOfLeafClasses;
import oquare.owlapi.metrics.basic.ClassesInSignature;
import oquare.owlapi.metrics.basic.DefinedClassesInSignature;
import oquare.owlapi.metrics.basic.DisjointClassesInSignature;
import oquare.owlapi.metrics.basic.InferredClassesInTheDomainOfProperties;
import oquare.owlapi.metrics.basic.InferredDirectSubClassesOfThing;
import oquare.owlapi.metrics.basic.InferredLeafClassesInSignature;
import oquare.owlapi.metrics.basic.InferredMaxDepthOfOntologyClasses;
import oquare.owlapi.metrics.basic.InferredMultipleParentClassesInSignature;
import oquare.owlapi.metrics.basic.InferredPathsFromLeavesToThing;
import oquare.owlapi.metrics.basic.InstancesInSignature;
import oquare.owlapi.metrics.basic.LabelsAndCommentsInSignature;
import oquare.owlapi.metrics.basic.PropertiesInSignature;
import oquare.owlapi.metrics.basic.UsageOfPropertiesInSignature;

import org.junit.Test;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.reasoner.InferenceType;

import um.owlapi2neo4jgraph.Neo4jGraphedOntology;
import um.owlapi2neo4jgraph.relationships.expanders.OwlClassExpander_InferredSubclasses;
import um.owlapiextension.RemoveImportsClosure;
import um.owlapiextension.reasoning.MyReasoner;
import um.owlapiextension.reasoning.MyReasonerFactory;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class test {

	private enum Type {
		OO_NO_IMPORTS, OO, OO_NO_IMPORTS_OWLAPIEXTENSION
	}
	
	private static final Type type = Type.OO_NO_IMPORTS;
	private static final Integer MAX_DEPTH_TO_SEARCH_PATHS = 100000;
		
	@Test
	public void test() throws Exception {
		try {
			OWLOntology ontology = null;
			switch (type) {
			case OO_NO_IMPORTS:
				ontology = OWLManager.createOWLOntologyManager().loadOntology(IRI.create(new URI("http://miuras.inf.um.es/ontologies/oo-noimports.owl")));			
				break;
			case OO:
				ontology = OWLManager.createOWLOntologyManager().loadOntology(IRI.create(new URI("http://bdi.si.ehu.es/bdi/wp-content/uploads/2016/06/MergeTrhOnt.owl")));
				break;
			case OO_NO_IMPORTS_OWLAPIEXTENSION:
				ontology = OWLManager.createOWLOntologyManager().loadOntology(IRI.create(new URI("http://miuras.inf.um.es/ontologies/oo.owl")));
				RemoveImportsClosure.deleteImports(ontology);
				break;
			default:
				break;
			}
		
			// Reason the ontology
			MyReasoner myreasoner = MyReasonerFactory.createDefaultReasoner(
					ReasonerType.ELK, 
					ontology, 
					InferenceType.values());
       
			// M1:
			ClassesInSignature clsInSignatura = new ClassesInSignature(ontology);
			System.out.println("ClassesInSignature: "+clsInSignatura.getOcs().size());
		
			// M2:
			InferredLeafClassesInSignature ilcis = new InferredLeafClassesInSignature(ontology, myreasoner.getReasoner());
			System.out.println("InferredLeafClassesInSignature: "+ilcis.getLcs().size());
		
			// R1: build the Neo4j graph
			OwlClassExpander_InferredSubclasses inferredModelExpander = new OwlClassExpander_InferredSubclasses(myreasoner.getReasoner());
			Neo4jGraphedOntology neo4jGraph = new Neo4jGraphedOntology(ontology, inferredModelExpander);
			// Calculate paths from leaves to thing
			InferredPathsFromLeavesToThing ipfl2t = new InferredPathsFromLeavesToThing(neo4jGraph.getFactory(), ontology, ilcis.getLcs(), MAX_DEPTH_TO_SEARCH_PATHS);
		
			// M3:
			InferredMaxDepthOfOntologyClasses imd = new InferredMaxDepthOfOntologyClasses(neo4jGraph, ipfl2t);
			System.out.println("InferredMaxDepthOfOntologyClasses: "+imd.getDeepestPath().size());

			// M4:
			AggregatedOfInferredDirectSuperClassesOfLeafClasses aidsclc = new AggregatedOfInferredDirectSuperClassesOfLeafClasses(ontology, myreasoner.getReasoner());
			System.out.println("AggregatedOfInferredDirectSuperClassesOfLeafClasses: "+aidsclc.getMpc().keySet().size());
		
			// M5:
			AggregatedOfInferredDirectSuperClasses aidsc = new AggregatedOfInferredDirectSuperClasses(ontology, myreasoner.getReasoner());
			System.out.println("AggregatedOfInferredDirectSuperClasses: "+aidsc.getMpc().keySet().size());
		
			// M6:
			InferredPathsFromLeavesToThing iplt = new InferredPathsFromLeavesToThing(
					neo4jGraph.getFactory(), 
					ontology, 
					ilcis.getLcs(), 
					imd.getDeepestPath().size()
					);
			System.out.println("InferredPathsFromLeavesToThing (1): "+iplt.getNumberOfPaths());
			System.out.println("InferredPathsFromLeavesToThing (2): "+iplt.getAggregatedOfPathLength());
	
			// M7: 
			InferredMultipleParentClassesInSignature impcs = new InferredMultipleParentClassesInSignature(ontology, myreasoner.getReasoner());
			Set<OWLClass> set = impcs.getImpc().keySet();
			for ( OWLClass cls : set ) {
				Collection<OWLClass> v = impcs.getImpc().get(cls);
				System.out.println(v.size());
			}
			System.out.println("InferredMultipleParentClassesInSignature: "+impcs.getImpc().keySet().size());

			// M8:
			PropertiesInSignature pis = new PropertiesInSignature(ontology);
			System.out.println("PropertiesInSignature (dp): "+pis.getDps().size());
			System.out.println("PropertiesInSignature (op): "+pis.getOps().size());
		
			// M9:
			InstancesInSignature iis = new InstancesInSignature(ontology);
			System.out.println("InstancesInSignature: "+iis.getIcs().size());
		
			// M10:
			UsageOfPropertiesInSignature upis = new UsageOfPropertiesInSignature(ontology, pis);
			System.out.println("UsageOfPropertiesInSignature (dp): "+upis.getDataPropertyUsage());
			System.out.println("UsageOfPropertiesInSignature (op): "+upis.getObjectPropertyUsage());
		
			// M11: 
			AggregatedOfInferredDirectSubClasses aoidsc = new AggregatedOfInferredDirectSubClasses(ontology, myreasoner.getReasoner());
			System.out.println("AggregatedOfInferredDirectSubClasses: "+aoidsc.getIsubcm().keySet().size());
		
			// M12:
			InferredDirectSubClassesOfThing idsct = new InferredDirectSubClassesOfThing(ontology, myreasoner.getReasoner());
			System.out.println("InferredDirectSubClassesOfThing: "+idsct.getIsot().size());
		
			// M13:
			LabelsAndCommentsInSignature lcis = new LabelsAndCommentsInSignature(ontology, clsInSignatura);
			System.out.println("LabelsAndCommentsInSignature (l): "+lcis.getLs().size());
			System.out.println("LabelsAndCommentsInSignature (c): "+lcis.getCs().size());
		
			// M14:
			InferredClassesInTheDomainOfProperties icdp = new InferredClassesInTheDomainOfProperties(ontology, myreasoner.getReasoner(), pis);
			System.out.println("InferredClassesInTheDomainOfProperties (l): "+icdp.getPropDom().keySet().size());
		
			// M15: 
			DefinedClassesInSignature dcs = new DefinedClassesInSignature(ontology, myreasoner, clsInSignatura);
			System.out.println("DefinedClassesInSignature: "+dcs.getDefcs().size());
		
			// M16: 
			DisjointClassesInSignature  djcs = new DisjointClassesInSignature(ontology);
			System.out.println("DisjointClassesInSignature: "+djcs.getDijcs().size());
		}
		catch ( Exception ex ) {
			ex.printStackTrace();
			System.exit(-1);
		}
	}

}
