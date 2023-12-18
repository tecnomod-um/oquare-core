package um.owlapiextension;

import java.util.Set;

import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

public class RemoveImportsClosure {

	public static boolean deleteImports ( OWLOntology owlOntology ) {
		
		Set<OWLOntology> importsClosure = owlOntology.getImports();

		// Remove imports closure
		OWLOntologyManager owlOntologyManager = owlOntology.getOWLOntologyManager();
		for ( OWLOntology currentImport : importsClosure ) {
			owlOntologyManager.removeOntology(currentImport);
		}
		
		return true;
		
	}
	
}
