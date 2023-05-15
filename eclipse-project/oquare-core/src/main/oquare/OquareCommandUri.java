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

public class OquareCommandUri {
	
	private static String directoryPath;
	
	private static void processOwlListFile(String inputFilePath, String outputDirectoryPath) {
		
		String line = null;
		BufferedReader reader;
		
		directoryPath = outputDirectoryPath;
		
		try {
			
			FileReader fileReader = new FileReader(new File(inputFilePath));
			reader = new BufferedReader(fileReader);
					
			while((line = reader.readLine()) != null) {
				
				System.out.println("sera analizada " + line);
				
				try {
					
					generateOwlOutTxt(line);			
				
				} catch (Throwable e) {
					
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
	
	private static void generateOwlOutTxt(String owlFilePath) {
		
		OquareSubcharacteristics subcharacteristics = new OquareSubcharacteristics();
		subcharacteristics.setOntology(owlFilePath);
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
			writer.println("URI: " + owlFilePath);
			writer.println();
			
			writer.println("Metametrics");
			writer.println("-----------");
			writer.println();
			
			writer.println("Numero de propiedades: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroPropiedades());
			writer.println("Numero de clases: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClases());
			writer.println("Numero de clases hoja: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClasesHoja());
			writer.println("Numero de padres directos: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaPadresDirectosClases());
			writer.println("Numero de padres directos hoja: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaPadresDirectosClasesHoja());
			writer.println("Numero de clases con mas de un padre directo: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroClasesMasDeUnPadreDirecto());
			writer.println("Numero de instancias: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getNumeroTotalDeInstancias());
			writer.println("Numero de relaciones totales: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaRelacionesClase());
			writer.println("Numero de relaciones de thing: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaRelacionesThing());
			writer.println("Numero de anotaciones: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaAnotaciones());
			writer.println("Numero de atributos: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getSumaAtributos());
			writer.println("Profundidad máxima: "+ model.getCharacteristics().getSubcharacteristics().getMetrics().getProfundidadMaxima());
			writer.println();
			writer.println();
			
			writer.println("Metrics");
			writer.println("-------");
			writer.println();
			
			writer.println("LCOMOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getLCOMOnto());
			writer.println("WMCOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getWMCOnto());
			writer.println("DITOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getDITOnto());
			writer.println("NACOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getNACOnto());
			writer.println("NOCOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getNOCOnto());
			writer.println("CBOOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getCBOOnto());
			writer.println("RFCOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getRFCOnto());
			writer.println("NOMOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getNOMOnto());
			writer.println("PROnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getRROnto());
			writer.println("AROnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getAROnto());
			writer.println("INROnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getINROnto());
			writer.println("CROnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getCROnto());
			writer.println("ANOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getANOnto());
			writer.println("TMOnto: " + model.getCharacteristics().getSubcharacteristics().getMetrics().getTMOnto());
			writer.println();
			writer.println();
			
			writer.println("Model, Characteristics and SubCharacteristics");
			writer.println("---------------------------------------------");
			writer.println();
			
			writer.println("Model: " + model.getOquareValue());
			
			writer.println("\tFunctional Adequacy: " + model.getCharacteristics().getFunctionalAdequacy());
			
			writer.println("\t\tReference Ontology: " + model.getCharacteristics().getSubcharacteristics().getReferenceOntology());
			writer.println("\t\tControlled Vocabulary: " + model.getCharacteristics().getSubcharacteristics().getControlledVocabulary());
			writer.println("\t\tSchema And Value Reconciliation: " + model.getCharacteristics().getSubcharacteristics().getSchemaAndValueReconciliation());
			writer.println("\t\tConsistent Search And Query: " + model.getCharacteristics().getSubcharacteristics().getConsistentSearchAndQuery());
			writer.println("\t\tKnowledge Acquisition: " + model.getCharacteristics().getSubcharacteristics().getKnowledgeAcquisition());
			writer.println("\t\tClustering And Similarity: " + model.getCharacteristics().getSubcharacteristics().getClusteringAndSimilarity());
			writer.println("\t\tIndexing And Linking: " + model.getCharacteristics().getSubcharacteristics().getIndexingAndLinking());
			writer.println("\t\tResults Representation: " + model.getCharacteristics().getSubcharacteristics().getResultsRepresentation());
			writer.println("\t\tText Analysis: " + model.getCharacteristics().getSubcharacteristics().getTextAnalysis());
			writer.println("\t\tGuidance And Decision Trees: " + model.getCharacteristics().getSubcharacteristics().getGuidanceAndDecisionTrees());
			writer.println("\t\tKnowledge Reuse: " + model.getCharacteristics().getSubcharacteristics().getKnowledgeReuse());
			writer.println("\t\tInfering: " + model.getCharacteristics().getSubcharacteristics().getInfering());
			
			writer.println("\tMaintainability: " + model.getCharacteristics().getMaintainability());
			
			writer.println("\t\tModularity: " + model.getCharacteristics().getSubcharacteristics().getModularity());
			writer.println("\t\tReusability: " + model.getCharacteristics().getSubcharacteristics().getReusability());
			writer.println("\t\tAnalysability: " + model.getCharacteristics().getSubcharacteristics().getAnalysability());
			writer.println("\t\tChangeability: " + model.getCharacteristics().getSubcharacteristics().getChangeability());
			writer.println("\t\tModification Stability: " + model.getCharacteristics().getSubcharacteristics().getModificationStability());
			writer.println("\t\tTesteability: " + model.getCharacteristics().getSubcharacteristics().getTesteability());
			
			writer.println("\tReliability: " + model.getCharacteristics().getReliability());
			
			writer.println("\t\tRecoverability: " + model.getCharacteristics().getSubcharacteristics().getRecoverability());
			writer.println("\t\tAvailability: " + model.getCharacteristics().getSubcharacteristics().getAvailability());
			
			writer.println("\tOperability: " + model.getCharacteristics().getOperability());
			
			writer.println("\t\tLerneability: " + model.getCharacteristics().getSubcharacteristics().getLerneability());
			
			writer.println("\tStructural: " + model.getCharacteristics().getStructural());
			
			writer.println("\t\tFormalisation: " + model.getCharacteristics().getSubcharacteristics().getFormalisation());
			writer.println("\t\tFormal Relation Support: " + model.getCharacteristics().getSubcharacteristics().getFormalRelationSupport());
			writer.println("\t\tCohesion: " + model.getCharacteristics().getSubcharacteristics().getCohesion());
			writer.println("\t\tConsistency: " + model.getCharacteristics().getSubcharacteristics().getConsistency());
			writer.println("\t\tRedundancy: " + model.getCharacteristics().getSubcharacteristics().getRedundancy());
			writer.println("\t\tTagledness: " + model.getCharacteristics().getSubcharacteristics().getTagledness());
			
			writer.println("\tTransferability: " + model.getCharacteristics().getTransferability());
			
			writer.println("\t\tAdaptability: " + model.getCharacteristics().getSubcharacteristics().getAdaptability());
			
			writer.println("\tCompatibility: " + model.getCharacteristics().getCompatibility());
			
			writer.println("\t\tReplaceability: " + model.getCharacteristics().getSubcharacteristics().getReplaceability());
			
			writer.close();
			bufferedWriter.close();
			fileWriter.close();
			
		} catch (IOException e) {
			
			e.printStackTrace();
			
		}
		
		System.out.println(outputFileName + " fue creado correctamente.");
				
	}
	

	public static void main(String[] args) {

		OquareCommandUri.processOwlListFile(args[0], args[1]);	

	}
	
}
