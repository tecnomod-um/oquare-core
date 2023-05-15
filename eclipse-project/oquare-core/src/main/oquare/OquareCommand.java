
package oquare;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;

import org.apache.commons.io.FilenameUtils;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.io.RDFXMLOntologyFormat;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

public class OquareCommand {
	

	private static String directoryPath;
	
	private static void processOwlListFile(String inputFilePath, String outputDirectoryPath) {

		String line = null;
		BufferedReader reader;

		directoryPath = outputDirectoryPath;

		try {

			FileReader fileReader = new FileReader(new File(inputFilePath));
			reader = new BufferedReader(fileReader);
			
			File tempDirectory = new File(directoryPath,"temp");
			tempDirectory.mkdir();
			
			OWLOntologyManager manager = OWLManager.createOWLOntologyManager();

			while((line = reader.readLine()) != null) {

				System.out.println("sera analizada " + line);

				try {				
					
					File tempFile = new File(tempDirectory,FilenameUtils.getName(line));					
					OWLOntology ontologiaowl = manager.loadOntology(IRI.create(line));
					manager.saveOntology(ontologiaowl,new RDFXMLOntologyFormat(),IRI.create(tempFile));
					generateOwlOutTxt(tempFile.getCanonicalPath());
				}
				catch (Throwable e) {
					System.out.println("La ontologia de la siguiente dirección no pudo ser analizada: " + line);
					continue;
				}
			}

			reader.close();
			fileReader.close();

		} catch (Exception e) {

			System.out.println("¿llego hasta aqui?");
			e.printStackTrace();
			
		}
			
	}
	
	public static void generateOwlOutTxt(String owlFilePath)  {
		
		OquareSubcharacteristics subcharacteristics = new OquareSubcharacteristics();
		subcharacteristics.setOntology("file:" + owlFilePath);;
		OquareCharacteristics characteristics = new OquareCharacteristics(subcharacteristics);
		OquareModel model = new OquareModel(characteristics);
		
		String owlFileName = FilenameUtils.getName(owlFilePath);
		
		Calendar calendar = Calendar.getInstance();
		String currentDate = calendar.get(Calendar.YEAR) + "-" + calendar.get(Calendar.MONTH) + "-" + calendar.get(Calendar.DAY_OF_MONTH) + "-" + calendar.get(Calendar.HOUR_OF_DAY) + "-" + calendar.get(Calendar.MINUTE) + "-" + calendar.get(Calendar.SECOND);
		
		String outputFileName = owlFileName + "_" + currentDate + ".out.txt";
		
		File oFile = new File(directoryPath, outputFileName);
		
		try {
			
			oFile.createNewFile();
			
			FileWriter fileWriter = new FileWriter(oFile);
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
			PrintWriter writer = new PrintWriter(bufferedWriter);
			
			writer.println("NAME: " + owlFileName);
			writer.println("URI: " +  owlFilePath);
			writer.println();
			
			writer.println("Metametrics");
			writer.println("-----------");
			writer.println();
			
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroPropiedades());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClases());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClasesHoja());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaPadresDirectosClases());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaPadresDirectosClasesHoja());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClasesMasDeUnPadreDirecto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroTotalDeInstancias());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaRelacionesClase());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaRelacionesThing());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaAnotaciones());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaAtributos());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getProfundidadMaxima());
			writer.println();
			writer.println();
			
			writer.println("Metrics");
			writer.println("-------");
			writer.println();
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getLCOMOnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getWMCOnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getDITOnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getNACOnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNOCOnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getCBOOnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getRFCOnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNOMOnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getRROnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getAROnto());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getMetrics().getINROnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getCROnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getANOnto());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getMetrics().getTMOnto());
			writer.println();
			writer.println();
			
			writer.println("Model, Characteristics and SubCharacteristics");
			writer.println("---------------------------------------------");
			writer.println();
			
			writer.println( + model.getOquareValue());
			
			writer.println( + model.getCharacteristics().getFunctionalAdequacy());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getReferenceOntology());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getControlledVocabulary());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getSchemaAndValueReconciliation());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getConsistentSearchAndQuery());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getKnowledgeAcquisition());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getClusteringAndSimilarity());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getIndexingAndLinking());
			writer.println (+ model.getCharacteristics().getSubcharacteristics().getResultsRepresentation());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getTextAnalysis());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getGuidanceAndDecisionTrees());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getKnowledgeReuse());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getInfering());
			
			writer.println( + model.getCharacteristics().getMaintainability());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getModularity());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getReusability());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getAnalysability());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getChangeability());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getModificationStability());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getTesteability());
			
			writer.println(+ model.getCharacteristics().getReliability());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getRecoverability());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getAvailability());
			
			writer.println( + model.getCharacteristics().getOperability());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getLerneability());
			
			writer.println( + model.getCharacteristics().getStructural());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getFormalisation());
			writer.println(+ model.getCharacteristics().getSubcharacteristics().getFormalRelationSupport());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getCohesion());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getConsistency());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getRedundancy());
			writer.println( + model.getCharacteristics().getSubcharacteristics().getTagledness());
			
			writer.println( + model.getCharacteristics().getTransferability());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getAdaptability());
			
			writer.println( + model.getCharacteristics().getCompatibility());
			
			writer.println( + model.getCharacteristics().getSubcharacteristics().getReplaceability());
			
			writer.close();
			bufferedWriter.close();
			fileWriter.close();
			
		} catch (IOException e) {
			
			e.printStackTrace();
			
		}
		
		System.out.println(outputFileName + " fue creado correctamente.");
				
	}
	
	public static void main(String[] args) {

	OquareCommand.processOwlListFile(args[0], args[1]);	

	}
	
}
