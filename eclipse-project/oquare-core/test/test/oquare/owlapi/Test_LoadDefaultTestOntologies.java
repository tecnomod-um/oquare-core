package oquare.owlapi;

import java.io.File;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import um.library.resources.ResourceInJarAsFile;

public class Test_LoadDefaultTestOntologies {

	public static final String ZFA_ONTOLOGY_RESOURCE_PATH = "resources/ontologyZFA.owl";
	public static final String PIZZA_ONTOLOGY_RESOURCE_PATH = "resources/pizza_consistent.owl";
	public static final String DEDRITIC_CELL_ONTOLOGY_RESOURCE_PATH = "resources/dendriticCell.7.1.1.owl"; 

	public static OWLOntology getZFAOntology () throws OWLOntologyCreationException {
		// Load the file from the resources
		File zfaOntology = getZFAOntologyFile();
		
		// Load the ontology with OWLApi
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		return manager.loadOntologyFromOntologyDocument(zfaOntology);
	}
	
	public static File getZFAOntologyFile () {
		// Load the file from the resources
		File zfaOntology = ResourceInJarAsFile.getResource(ZFA_ONTOLOGY_RESOURCE_PATH);
		return zfaOntology;
	}

	
	public static OWLOntology getPizzaOntology () throws OWLOntologyCreationException {
		// Load the file from the resources
		File pizzaOntology = getPizzaOntologyFile();
		
		// Load the ontology with OWLApi
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		return manager.loadOntologyFromOntologyDocument(pizzaOntology);
	}
	
	public static File getPizzaOntologyFile () {
		// Load the file from the resources
		File pizzaOntology = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_RESOURCE_PATH);
		return pizzaOntology;
	}
	
	public static OWLOntology getDendriticCellOntology () throws OWLOntologyCreationException {
		// Load the file from the resources
		File denditricOntology = getDendriticCellOntologyFile();
		
		// Load the ontology with OWLApi
		OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
		return manager.loadOntologyFromOntologyDocument(denditricOntology);
	}
	
	public static File getDendriticCellOntologyFile () {
		File denditricOntology = ResourceInJarAsFile.getResource(DEDRITIC_CELL_ONTOLOGY_RESOURCE_PATH);
		return denditricOntology;
	}
	
	
	
}
