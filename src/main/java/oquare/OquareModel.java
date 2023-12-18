package oquare;

public class OquareModel {
	
	private OquareCharacteristics characteristics;
	
	private double FunctionalAdequacy;
	private double Maintainability;
	private double Reliability;
	private double Operability;
	private double Structural;
	private double Transferability;
	private double Compatibility;
	
	
	public OquareModel(OquareCharacteristics characteristics) {
		
		this.characteristics = characteristics;
		
		this.FunctionalAdequacy = characteristics.getFunctionalAdequacy();
		this.Maintainability = characteristics.getMaintainability();
		this.Reliability = characteristics.getReliability();
		this.Operability = characteristics.getOperability();
		this.Structural = characteristics.getStructural();
		this.Transferability = characteristics.getTransferability();
		this.Compatibility = characteristics.getCompatibility();
		
	}
	
	
	
	/**
	 * @return the characteristics
	 */
	public OquareCharacteristics getCharacteristics() {
		return characteristics;
	}



	public double getOquareValue(){
		
		double FunctionalAdequacyWeight = 1;
		double MaintainabilityWeight = 1;
		double ReliabilityWeight = 1;
		double OperabilityWeight = 1;
		double StructuralWeight = 1;
		double TransferabilityWeight = 1;
		double CompatibilityWeight = 1;
		
		double numerator = (FunctionalAdequacyWeight*this.FunctionalAdequacy) + (MaintainabilityWeight*this.Maintainability) + (ReliabilityWeight*this.Reliability) + (OperabilityWeight*this.Operability) + (StructuralWeight*this.Structural) + (TransferabilityWeight*this.Transferability) + (CompatibilityWeight*this.Compatibility);
		double denominator = FunctionalAdequacyWeight + MaintainabilityWeight + ReliabilityWeight + OperabilityWeight + StructuralWeight + TransferabilityWeight + CompatibilityWeight;
		
		return numerator/denominator;
		
	}
	
//	public static void main(String[] args) {
//		
//		OquareSubcharacteristics subcharacteristics;
//		OquareCharacteristics characteristics;
//		OquareModel model;
//		
//		subcharacteristics = new OquareSubcharacteristics();
//		subcharacteristics.setOntology(args[0]);
//		characteristics = new OquareCharacteristics(subcharacteristics);
//		model = new OquareModel(characteristics);
//		
//		System.out.println("RESULTADOS");
//		System.out.println("----------");
//		
//		System.out.println("Model: " + model.getOquareValue());
//		
//		System.out.println("\tFunctional Adequacy: " + model.getCharacteristics().getFunctionalAdequacy());
//		
//		System.out.println("\t\tReference Ontology: " + model.getCharacteristics().getSubcharacteristics().getReferenceOntology());
//		System.out.println("\t\tControlled Vocabulary: " + model.getCharacteristics().getSubcharacteristics().getControlledVocabulary());
//		System.out.println("\t\tSchema And Value Reconciliation: " + model.getCharacteristics().getSubcharacteristics().getSchemaAndValueReconciliation());
//		System.out.println("\t\tConsistent Search And Query: " + model.getCharacteristics().getSubcharacteristics().getConsistentSearchAndQuery());
//		System.out.println("\t\tKnowledge Acquisition: " + model.getCharacteristics().getSubcharacteristics().getKnowledgeAcquisition());
//		System.out.println("\t\tClustering And Similarity: " + model.getCharacteristics().getSubcharacteristics().getClusteringAndSimilarity());
//		System.out.println("\t\tIndexing And Linking: " + model.getCharacteristics().getSubcharacteristics().getIndexingAndLinking());
//		System.out.println("\t\tResults Representation: " + model.getCharacteristics().getSubcharacteristics().getResultsRepresentation());
//		System.out.println("\t\tText Analysis: " + model.getCharacteristics().getSubcharacteristics().getTextAnalysis());
//		System.out.println("\t\tGuidance And Decision Trees: " + model.getCharacteristics().getSubcharacteristics().getGuidanceAndDecisionTrees());
//		System.out.println("\t\tKnowledge Reuse: " + model.getCharacteristics().getSubcharacteristics().getKnowledgeReuse());
//		System.out.println("\t\tInfering: " + model.getCharacteristics().getSubcharacteristics().getInfering());
//		
//		System.out.println("\tMaintainability: " + model.getCharacteristics().getMaintainability());
//		
//		System.out.println("\t\tModularity: " + model.getCharacteristics().getSubcharacteristics().getModularity());
//		System.out.println("\t\tReusability: " + model.getCharacteristics().getSubcharacteristics().getReusability());
//		System.out.println("\t\tAnalysability: " + model.getCharacteristics().getSubcharacteristics().getAnalysability());
//		System.out.println("\t\tChangeability: " + model.getCharacteristics().getSubcharacteristics().getChangeability());
//		System.out.println("\t\tModification Stability: " + model.getCharacteristics().getSubcharacteristics().getModificationStability());
//		System.out.println("\t\tTesteability: " + model.getCharacteristics().getSubcharacteristics().getTesteability());
//		
//		System.out.println("\tReliability: " + model.getCharacteristics().getReliability());
//		
//		System.out.println("\t\tRecoverability: " + model.getCharacteristics().getSubcharacteristics().getRecoverability());
//		System.out.println("\t\tAvailability: " + model.getCharacteristics().getSubcharacteristics().getAvailability());
//		
//		System.out.println("\tOperability: " + model.getCharacteristics().getOperability());
//		
//		System.out.println("\t\tLerneability: " + model.getCharacteristics().getSubcharacteristics().getLerneability());
//		
//		System.out.println("\tStructural: " + model.getCharacteristics().getStructural());
//		
//		System.out.println("\t\tFormalisation: " + model.getCharacteristics().getSubcharacteristics().getFormalisation());
//		System.out.println("\t\tFormal Relation Support: " + model.getCharacteristics().getSubcharacteristics().getFormalRelationSupport());
//		System.out.println("\t\tCohesion: " + model.getCharacteristics().getSubcharacteristics().getCohesion());
//		System.out.println("\t\tConsistency: " + model.getCharacteristics().getSubcharacteristics().getConsistency());
//		System.out.println("\t\tRedundancy: " + model.getCharacteristics().getSubcharacteristics().getRedundancy());
//		System.out.println("\t\tTagledness: " + model.getCharacteristics().getSubcharacteristics().getTagledness());
//		
//		System.out.println("\tTransferability: " + model.getCharacteristics().getTransferability());
//		
//		System.out.println("\t\tAdaptability: " + model.getCharacteristics().getSubcharacteristics().getAdaptability());
//		
//		System.out.println("\tCompatibility: " + model.getCharacteristics().getCompatibility());
//		
//		System.out.println("\t\tReplaceability: " + model.getCharacteristics().getSubcharacteristics().getReplaceability());
//		
//	}

}
