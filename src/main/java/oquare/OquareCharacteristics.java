package oquare;

public class OquareCharacteristics {

	private OquareSubcharacteristics subcharacteristics;

	private double referenceOntology;
	private double controlledVocabulary;
	private double schemaAndValueReconciliation;
	private double consistentSearchAndQuery;
	private double knowledgeAcquisition;
	private double clusteringAndSimilarity;
	private double indexingAndLinking;
	private double resultsRepresentation;
	private double textAnalysis;
	private double guidanceAndDecisionTrees;
	private double knowledgeReuse;
	private double infering;
	private double modularity;
	private double reusability;
	private double analysability;
	private double changeability;
	private double modificationStability;
	private double testeability;
	private double recoverability;
	private double availability;
	private double lerneability;
	private double formalisation;
	private double formalRelationSupport;
	private double cohesion;
	private double consistency;
	private double redundancy;
	private double tagledness;
	private double adaptability;
	private double replaceability;

	public OquareCharacteristics(OquareSubcharacteristics subcharacteristics) {

		if (subcharacteristics.getState() == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede crear el objeto OquareCharacteristics. El argumento de entrada no esta listo para ser usado.");

		this.subcharacteristics = subcharacteristics;

		this.referenceOntology = subcharacteristics.getReferenceOntology();
		this.controlledVocabulary = subcharacteristics.getControlledVocabulary();
		this.schemaAndValueReconciliation = subcharacteristics.getSchemaAndValueReconciliation();
		this.consistentSearchAndQuery = subcharacteristics.getConsistentSearchAndQuery();
		this.knowledgeAcquisition = subcharacteristics.getKnowledgeAcquisition();
		this.clusteringAndSimilarity = subcharacteristics.getClusteringAndSimilarity();
		this.indexingAndLinking = subcharacteristics.getIndexingAndLinking();
		this.resultsRepresentation = subcharacteristics.getResultsRepresentation();
		this.textAnalysis = subcharacteristics.getTextAnalysis();
		this.guidanceAndDecisionTrees = subcharacteristics.getGuidanceAndDecisionTrees();
		this.knowledgeReuse = subcharacteristics.getKnowledgeReuse();
		this.infering = subcharacteristics.getInfering();
		this.modularity = subcharacteristics.getModularity();
		this.reusability = subcharacteristics.getReusability();
		this.analysability = subcharacteristics.getAnalysability();
		this.changeability = subcharacteristics.getChangeability();
		this.modificationStability = subcharacteristics.getModificationStability();
		this.testeability = subcharacteristics.getTesteability();
		this.recoverability = subcharacteristics.getRecoverability();
		this.availability = subcharacteristics.getAvailability();
		this.lerneability = subcharacteristics.getLerneability();
		this.formalisation = subcharacteristics.getFormalisation();
		this.formalRelationSupport = subcharacteristics.getFormalRelationSupport();
		this.cohesion = subcharacteristics.getCohesion();
		this.consistency = subcharacteristics.getConsistency();
		this.redundancy = subcharacteristics.getRedundancy();
		this.tagledness = subcharacteristics.getTagledness();
		this.adaptability = subcharacteristics.getAdaptability();
		this.replaceability = subcharacteristics.getReplaceability();

	}
	
	

	/**
	 * @return the subcharacteristics
	 */
	public OquareSubcharacteristics getSubcharacteristics() {
		
		return subcharacteristics;
		
	}


	public double getFunctionalAdequacy() {
		
		double referenceOntologyWeight = 1;
		double controlledVocabularyWeight = 1;
		double schemaAndValueReconciliationWeight = 1;
		double consistentSearchAndQueryWeight = 1;
		double knowledgeAcquisitionWeight = 1;
		double clusteringAndSimilarityWeight = 1;
		double indexingAndLinkingWeight = 1;
		double resultsRepresentationWeight = 1;
		double textAnalysisWeight = 1;
		double guidanceAndDecisionTreesWeight = 1;
		double knowledgeReuseWeight = 1;
		double inferingWeight = 1;
		
		double numerator = (referenceOntologyWeight*this.referenceOntology) + (controlledVocabularyWeight*this.controlledVocabulary) + (schemaAndValueReconciliationWeight*this.schemaAndValueReconciliation) + (consistentSearchAndQueryWeight*this.consistentSearchAndQuery) + (knowledgeAcquisitionWeight*this.knowledgeAcquisition) + (clusteringAndSimilarityWeight*this.clusteringAndSimilarity) + (indexingAndLinkingWeight*this.indexingAndLinking) + (resultsRepresentationWeight*this.resultsRepresentation) + (textAnalysisWeight*this.textAnalysis) + (guidanceAndDecisionTreesWeight*this.guidanceAndDecisionTrees) + (knowledgeReuseWeight*this.knowledgeReuse) + (inferingWeight*this.infering);
		double denominator = referenceOntologyWeight + controlledVocabularyWeight + schemaAndValueReconciliationWeight + consistentSearchAndQueryWeight + knowledgeAcquisitionWeight + clusteringAndSimilarityWeight + indexingAndLinkingWeight + resultsRepresentationWeight + textAnalysisWeight + guidanceAndDecisionTreesWeight + knowledgeReuseWeight + inferingWeight;
		
		return numerator/denominator;
		
	}

	public double getMaintainability() {
		
		double modularityWeight = 1;
		double reusabilityWeight = 1;
		double analysabilityWeight = 1;
		double changeabilityWeight = 1;
		double modificationStabilityWeight = 1;
		double testeabilityWeight = 1;
		
		double numerator = (modularityWeight*this.modularity) + (reusabilityWeight*this.reusability) + (analysabilityWeight*this.analysability) + (changeabilityWeight*this.changeability) + (modificationStabilityWeight*this.modificationStability) + (testeabilityWeight*this.testeability);
		double denominator = modularityWeight + reusabilityWeight + analysabilityWeight + changeabilityWeight + modificationStabilityWeight + testeabilityWeight;
		
		return numerator/denominator;
		
	}

	public double getReliability() {
		
		double recoverabilityWeight = 1;
		double availabilityWeight = 1;
		
		double numerator = (recoverabilityWeight*this.recoverability) + (availabilityWeight*this.availability);
		double denominator = recoverabilityWeight + availabilityWeight;
		
		return numerator/denominator;
		
	}

	public double getOperability() {
		
		double lerneabilityWeight = 1;
		
		double numerator = (lerneabilityWeight*this.lerneability);
		double denominator = lerneabilityWeight;
		
		return numerator/denominator;
		
	}

	public double getStructural() {
		
		double formalisationWeight = 1;
		double formalRelationSupportWeight = 1;
		double cohesionWeight = 1;
		double consistencyWeight = 1;
		double redundancyWeight = 1;
		double taglednessWeight = 1;
		
		double numerator = (formalisationWeight*this.formalisation) + (formalRelationSupportWeight*this.formalRelationSupport) + (cohesionWeight*this.cohesion) + (consistencyWeight*this.consistency) + (redundancyWeight*this.redundancy) + (taglednessWeight*this.tagledness);
		double denominator = formalisationWeight + formalRelationSupportWeight + cohesionWeight + consistencyWeight + redundancyWeight + taglednessWeight;
		
		return numerator/denominator;
		
	}

	public double getTransferability() {
		
		double adaptabilityWeight = 1;
		
		double numerator = (adaptabilityWeight*this.adaptability);
		double denominator = adaptabilityWeight;
		
		return numerator/denominator;
		
	}

	public double getCompatibility() {
		
		double replaceabilityWeight = 1;
		
		double numerator = (replaceabilityWeight*this.replaceability);
		double denominator = replaceabilityWeight;
		
		return numerator/denominator;
		
	}
}
