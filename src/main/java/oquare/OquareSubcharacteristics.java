package oquare;

import java.util.logging.Logger;

import um.gwt.shared.oquare.astrid.Scale;
import um.gwt.shared.oquare.astrid.Interval;
import um.gwt.shared.oquare.astrid.EndpointStates;;

//TODO escribir documentacion
//TODO escribir junit
/**
 * @author franma
 * 
 */
public class OquareSubcharacteristics {

	protected OquareSubcharacteristicsStates state;

	protected Scale scale01; // Se usa con LCOMOnto y NOMOnto
	protected Scale scale02; // Se usa con WMCOnto
	protected Scale scale03; // Se usa con CBOOnto, DITOnto, NACOnto
	protected Scale scale04; // Se usa con NOCOnto y RFCOnto
	protected Scale scale05; // Se usa con ANOnto, AROnto, CROnto, INROnto y
								// RROnto
	protected Scale scale06; // Se usa con Formal Degree
	protected Scale scale07; // Se usa con Consistency
	protected Scale scale08; // Se usa con TMOnto

	protected CopyOfOquareMetrics metrics;

	/*
	 * Métricas escaladas
	 */

	protected double scaledANOnto;
	protected double scaledAROnto;
	protected double scaledCBOOnto;
	protected double scaledCROnto;
	protected double scaledDITOnto;
	protected double scaledINROnto;
	protected double scaledLCOMOnto;
	protected double scaledNACOnto;
	protected double scaledNOCOnto;
	protected double scaledNOMOnto;
	protected double scaledRFCOnto;
	protected double scaledRROnto;
	protected double scaledTMOnto;
	protected double scaledWMCOnto;
	protected double scaledConsistency;
	protected double scaledFormalDegree;

	/**
	 * 
	 */
	public OquareSubcharacteristics() {

		this.scale01 = new Scale(new Interval(EndpointStates.OPEN, 8),
				new Interval(EndpointStates.OPEN, 6, 8, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 4, 6, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 2, 4, EndpointStates.CLOSED),
				// new Interval(2, EndpointStates.CLOSED));
				new Interval(2, EndpointStates.OPEN));

		this.scale02 = new Scale(new Interval(EndpointStates.OPEN, 15),
				new Interval(EndpointStates.OPEN, 11, 15, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 8, 11, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 5, 8, EndpointStates.CLOSED),
				// new Interval(5, EndpointStates.CLOSED));
				new Interval(5, EndpointStates.OPEN));

		this.scale03 = new Scale(new Interval(EndpointStates.OPEN, 8),
				new Interval(EndpointStates.OPEN, 6, 8, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 4, 6, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 2, 4, EndpointStates.CLOSED),
				// new Interval(EndpointStates.CLOSED, 1, 2,
				// EndpointStates.CLOSED));
				new Interval(EndpointStates.INFINITE, 1, 2, EndpointStates.CLOSED));

		this.scale04 = new Scale(new Interval(EndpointStates.OPEN, 12),
				new Interval(EndpointStates.OPEN, 8, 12, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 6, 8, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 3, 6, EndpointStates.CLOSED),
				// new Interval(EndpointStates.CLOSED, 1, 3,
				// EndpointStates.CLOSED));
				new Interval(EndpointStates.INFINITE, 1, 3, EndpointStates.CLOSED));

		this.scale05 = new Scale(new Interval(EndpointStates.INFINITE, 0, 0.20, EndpointStates.CLOSED),
				// new Interval(EndpointStates.CLOSED, 0, 0.20,
				// EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.20, 0.40, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.40, 0.60, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.60, 0.80, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.80));

		this.scale06 = new Scale(new Interval(), new Interval(), new Interval(), new Interval(),
				new Interval(EndpointStates.INFINITE, 0, 0, EndpointStates.INFINITE));

		this.scale07 = new Scale(new Interval(), new Interval(), new Interval(), new Interval(),
				new Interval(EndpointStates.INFINITE, 0, 0, EndpointStates.INFINITE));

		this.scale08 = new Scale(new Interval(EndpointStates.OPEN, 0.80),
				new Interval(EndpointStates.OPEN, 0.60, 0.80, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.40, 0.60, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.20, 0.40, EndpointStates.CLOSED),
				// new Interval(EndpointStates.CLOSED, 0, 0.20,
				// EndpointStates.CLOSED)
				new Interval(EndpointStates.OPEN, 0, 0.20, EndpointStates.CLOSED));

		this.state = OquareSubcharacteristicsStates.NOT_CONFIGURED;

	}

	/**
	 * @param ontology
	 */
	public OquareSubcharacteristics(String ontology) {

		this();
		this.setOntology(ontology);

	}

	/**
	 * @param ontology
	 */
	public void setOntology(String ontology) {

		/*
		 * if (this.state == OquareSubcharacteristicsStates.CONFIGURED) throw
		 * new IllegalStateException(
		 * "No se puede llamar a setOntology. El estado del objeto es CONFIGURED."
		 * );
		 * 
		 * this.metrics = new CopyOfOquareMetrics(ontology);
		 * 
		 * this.scaledANOnto = scale05.getScaledValue(metrics.getANOnto());
		 * this.scaledAROnto = scale05.getScaledValue(metrics.getAROnto());
		 * this.scaledCBOOnto = scale03.getScaledValue(metrics.getCBOOnto());
		 * this.scaledCROnto = scale05.getScaledValue(metrics.getCROnto());
		 * this.scaledDITOnto = scale03.getScaledValue(metrics.getDITOnto());
		 * this.scaledINROnto = scale05.getScaledValue(metrics.getINROnto());
		 * this.scaledLCOMOnto = scale01.getScaledValue(metrics.getLCOMOnto());
		 * this.scaledNACOnto = scale03.getScaledValue(metrics.getNACOnto());
		 * this.scaledNOCOnto = scale04.getScaledValue(metrics.getNOCOnto());
		 * this.scaledNOMOnto = scale01.getScaledValue(metrics.getNOMOnto());
		 * this.scaledRFCOnto = scale04.getScaledValue(metrics.getRFCOnto());
		 * this.scaledRROnto = scale05.getScaledValue(metrics.getRROnto());
		 * this.scaledTMOnto = scale03.getScaledValue(metrics.getTMOnto());
		 * this.scaledWMCOnto = scale02.getScaledValue(metrics.getWMCOnto());
		 * this.scaledConsistency = scale07.getScaledValue(1);
		 * this.scaledFormalDegree = scale06.getScaledValue(1);
		 * 
		 * System.out.println("ANOnto"+this.scaledANOnto);
		 * System.out.println("AROnto"+this.scaledAROnto );
		 * System.out.println("CBOOnto"+this.scaledCBOOnto);
		 * System.out.println("CROnto"+this.scaledCROnto );
		 * System.out.println("DITOnto"+this.scaledDITOnto);
		 * System.out.println("INROnto"+this.scaledINROnto);
		 * System.out.println("LCOMOnto"+this.scaledLCOMOnto);
		 * System.out.println("NACOnto"+this.scaledNACOnto );
		 * System.out.println("NOCOnto"+this.scaledNOCOnto );
		 * System.out.println("NOMOnto"+this.scaledNOMOnto );
		 * System.out.println("RFCOnto"+this.scaledRFCOnto );
		 * System.out.println("RROnto"+this.scaledRROnto );
		 * System.out.println("TMOnto"+this.scaledTMOnto);
		 * System.out.println("WMCOnto"+this.scaledWMCOnto );
		 * System.out.println("ScaledConsistency"+this.scaledConsistency);
		 * System.out.println("FormalDegree"+this.scaledFormalDegree);
		 * 
		 * this.state = OquareSubcharacteristicsStates.CONFIGURED;
		 */

	}

	/**
	 * @return the state
	 */
	public OquareSubcharacteristicsStates getState() {

		return state;

	}

	/**
	 * @return the metrics
	 */
	public CopyOfOquareMetrics getMetrics() {

		return metrics;

	}

	/**
	 * @return the scaledANOnto
	 */
	public double getScaledANOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledANOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledANOnto;

	}

	/**
	 * @return the scaledAROnto
	 */
	public double getScaledAROnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledAROnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledAROnto;

	}

	/**
	 * @return the scaledCBOOnto
	 */
	public double getScaledCBOOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledCBOOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledCBOOnto;

	}

	/**
	 * @return the scaledCROnto
	 */
	public double getScaledCROnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledCROnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledCROnto;

	}

	/**
	 * @return the scaledDITOnto
	 */
	public double getScaledDITOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledDITOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledDITOnto;

	}

	/**
	 * @return the scaledINROnto
	 */
	public double getScaledINROnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledINROnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledINROnto;

	}

	/**
	 * @return the scaledLCOMOnto
	 */
	public double getScaledLCOMOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledLCOMOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledLCOMOnto;

	}

	/**
	 * @return the scaledNACOnto
	 */
	public double getScaledNACOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledNACOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledNACOnto;

	}

	/**
	 * @return the scaledNOCOnto
	 */
	public double getScaledNOCOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledNOCOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledNOCOnto;

	}

	/**
	 * @return the scaledNOMOnto
	 */
	public double getScaledNOMOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledNOMOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledNOMOnto;

	}

	/**
	 * @return the scaledRFCOnto
	 */
	public double getScaledRFCOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledRFCOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledRFCOnto;

	}

	/**
	 * @return the scaledRROnto
	 */
	public double getScaledRROnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledRROnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledRROnto;

	}

	/**
	 * @return the scaledTMOnto
	 */
	public double getScaledTMOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledTMOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledTMOnto;

	}

	/**
	 * @return the WMCOnto
	 */
	public double getScaledWMCOnto() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledWMCOnto. El estado del objeto es NOT_CONFIGURED.");

		return this.scaledWMCOnto;

	}

	/**
	 * @return the scaledConsistency
	 */
	public double getScaledConsistency() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledConsistency. El estado del objeto es NOT_CONFIGURED.");

		return scaledConsistency;

	}

	/**
	 * @return the scaledFormalDegree
	 */
	public double getScaledFormalDegree() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getScaledFormalDegree. El estado del objeto es NOT_CONFIGURED.");

		return scaledFormalDegree;

	}

	/**
	 * @param influence
	 * @param value
	 * @return
	 */
	private double influencedValue(Influences influence, double value) {

		if ((value < 1) || (value > 5))

			throw new IllegalArgumentException(
					"No se puede llamar a influencedValue. value debe ser un valor comprendido entre 1 y 5.");

		if (influence == Influences.NEGATIVE) {

			return 6 - value;

		}

		return value;

	}

	public double getReferenceOntology() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getReferenceOntology. El estado del objeto es NOT_CONFIGURED.");

		try {
			double RROntoWeight = 1;
			double formalDegreeWeight = 1;

			double numerator = (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto))
					+ (formalDegreeWeight * this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = RROntoWeight + formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getReferenceOntology: " + ex.getMessage());
		}

	}

	public double getControlledVocabulary() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getControlledVocabulary. El estado del objeto es NOT_CONFIGURED.");

		try {
			double ANOntoWeight = 1;

			double numerator = (ANOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledANOnto));
			double denominator = ANOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getControlledVocabulary: " + ex.getMessage());
		}

	}

	public double getSchemaAndValueReconciliation() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getSchemaAndValueReconciliation. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double RROntoWeight = 1;
			double consistencyWeight = 1;
			double formalDegreeWeight = 1;

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto))
					+ (consistencyWeight * this.influencedValue(Influences.POSITIVE, this.scaledConsistency))
					+ (formalDegreeWeight * this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = AROntoWeight + RROntoWeight + consistencyWeight + formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getSchemaAndValueReconciliation: " + ex.getMessage());
		}

	}

	public double getConsistentSearchAndQuery() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getConsistentSearchAndQuery. El estado del objeto es NOT_CONFIGURED.");

		try {
			double ANOntoWeight = 1;
			double AROntoWeight = 1;
			double INROntoWeight = 1;
			double RROntoWeight = 1;
			double formalDegreeWeight = 1;

			double numerator = (ANOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledANOnto))
					+ (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (INROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledINROnto))
					+ (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto))
					+ (formalDegreeWeight * this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = ANOntoWeight + AROntoWeight + INROntoWeight + RROntoWeight + formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getConsistentSearchAndQuery: " + ex.getMessage());
		}

	}

	public double getKnowledgeAcquisition() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getKnowledgeAcquisition. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double NOMOntoWeight = 1;
			double RROntoWeight = 1;

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto));
			double denominator = AROntoWeight + NOMOntoWeight + RROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getKnowledgeAcquisition: " + ex.getMessage());
		}

	}

	public double getClusteringAndSimilarity() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getClusteringAndSimilarity. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double RROntoWeight = 1;

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto));
			double denominator = AROntoWeight + RROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getClusteringAndSimilarity: " + ex.getMessage());
		}

	}

	public double getIndexingAndLinking() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getIndexingAndLinking. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double INROntoWeight = 1;
			double RROntoWeight = 1;

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (INROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledINROnto))
					+ (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto));
			double denominator = AROntoWeight + INROntoWeight + RROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getIndexingAndLinking: " + ex.getMessage());
		}

	}

	public double getResultsRepresentation() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getResultsRepresentation. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double CROntoWeight = 1;

			double v = CROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCROnto);

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (CROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCROnto));
			double denominator = AROntoWeight + CROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getResultsRepresentation: " + ex.getMessage());
		}

	}

	public double getTextAnalysis() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getTextAnalysis. El estado del objeto es NOT_CONFIGURED.");

		try {
			double formalDegreeWeight = 1;

			double numerator = (formalDegreeWeight
					* this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getTextAnalysis: " + ex.getMessage());
		}

	}

	public double getGuidanceAndDecisionTrees() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getGuidanceAndDecisionTrees. El estado del objeto es NOT_CONFIGURED.");

		try {
			double AROntoWeight = 1;
			double INROntoWeight = 1;

			double numerator = (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (INROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledINROnto));
			double denominator = AROntoWeight + INROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getGuidanceAndDecisionTrees: " + ex.getMessage());
		}

	}

	public double getKnowledgeReuse() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getKnowledgeReuse. El estado del objeto es NOT_CONFIGURED.");

		try {
			double ANOntoWeight = 1;
			double AROntoWeight = 1;
			double INROntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NACOntoWeight = 1;
			double NOMOntoWeight = 1;
			double consistencyWeight = 1;
			double formalDegreeWeight = 1;

			double numerator = (ANOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledANOnto))
					+ (AROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledAROnto))
					+ (INROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledINROnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NACOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNACOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (consistencyWeight * this.influencedValue(Influences.POSITIVE, this.scaledConsistency))
					+ (formalDegreeWeight * this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = ANOntoWeight + AROntoWeight + INROntoWeight + LCOMOntoWeight + NACOntoWeight
					+ NOMOntoWeight + consistencyWeight + formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getKnowledgeReuse: " + ex.getMessage());
		}

	}

	public double getInfering() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getInfering. El estado del objeto es NOT_CONFIGURED.");

		try {
			double formalDegreeWeight = 1;

			double numerator = (formalDegreeWeight
					* this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getInfering: " + ex.getMessage());
		}

	}

	public double getModularity() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getModularity. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getModularity: " + ex.getMessage());
		}

	}

	public double getReusability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getReusability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double DITOntoWeight = 1;
			double NOCOntoWeight = 1;
			double NOMOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (NOCOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledNOCOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + DITOntoWeight + NOCOntoWeight + NOMOntoWeight + RFCOntoWeight
					+ WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getReusability: " + ex.getMessage());
		}

	}

	public double getAnalysability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getAnalysability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double DITOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOMOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + DITOntoWeight + LCOMOntoWeight + NOMOntoWeight + RFCOntoWeight
					+ WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getAnalysability: " + ex.getMessage());
		}

	}

	public double getChangeability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getChangeability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double DITOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOCOntoWeight = 1;
			double NOMOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NOCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOCOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + DITOntoWeight + LCOMOntoWeight + NOCOntoWeight + NOMOntoWeight
					+ RFCOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getChangeability: " + ex.getMessage());
		}

	}

	public double getModificationStability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getModificationStability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOCOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NOCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOCOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + LCOMOntoWeight + NOCOntoWeight + RFCOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getModificationStability: " + ex.getMessage());
		}

	}

	public double getTesteability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getTesteability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double DITOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOMOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + DITOntoWeight + LCOMOntoWeight + NOMOntoWeight + RFCOntoWeight
					+ WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getTesteability: " + ex.getMessage());
		}

	}

	public double getRecoverability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getRecoverability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double DITOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOMOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (DITOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledDITOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledLCOMOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledNOMOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledWMCOnto));
			double denominator = DITOntoWeight + LCOMOntoWeight + NOMOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getRecoverability: " + ex.getMessage());
		}

	}

	public double getAvailability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getAvailability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double LCOMOntoWeight = 1;

			double numerator = (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto));
			double denominator = LCOMOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getAvailability: " + ex.getMessage());
		}

	}

	public double getLerneability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getLerneability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double LCOMOntoWeight = 1;
			double NOCOntoWeight = 1;
			double NOMOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto))
					+ (NOCOntoWeight * this.influencedValue(Influences.NEGATIVE, this.scaledNOCOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + LCOMOntoWeight + NOCOntoWeight + NOMOntoWeight + RFCOntoWeight
					+ WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getLerneability: " + ex.getMessage());
		}

	}

	public double getFormalisation() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getFormalisation. El estado del objeto es NOT_CONFIGURED.");

		try {
			double formalDegreeWeight = 1;

			double numerator = (formalDegreeWeight
					* this.influencedValue(Influences.POSITIVE, this.scaledFormalDegree));
			double denominator = formalDegreeWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getFormalisation: " + ex.getMessage());
		}

	}

	public double getFormalRelationSupport() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getFormalRelationSupport. El estado del objeto es NOT_CONFIGURED.");

		try {
			double RROntoWeight = 1;

			double numerator = (RROntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRROnto));
			double denominator = RROntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getFormalRelationSupport: " + ex.getMessage());
		}

	}

	public double getCohesion() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getCohesion. El estado del objeto es NOT_CONFIGURED.");

		try {
			double LCOMOntoWeight = 1;

			double numerator = (LCOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledLCOMOnto));
			double denominator = LCOMOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getCohesion: " + ex.getMessage());
		}

	}

	public double getConsistency() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getConsistency. El estado del objeto es NOT_CONFIGURED.");

		try {
			double consistencyWeight = 1;

			double numerator = (consistencyWeight * this.influencedValue(Influences.POSITIVE, this.scaledConsistency));
			double denominator = consistencyWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getConsistency: " + ex.getMessage());
		}

	}

	public double getRedundancy() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getRedundancy. El estado del objeto es NOT_CONFIGURED.");

		try {

			double ANOntoWeight = 1;

			double numerator = (ANOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledANOnto));
			double denominator = ANOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getRedundancy: " + ex.getMessage());
		}

	}

	public double getTagledness() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getTagledness. El estado del objeto es NOT_CONFIGURED.");

		try {
			double TMOntoWeight = 1;

			double numerator = (TMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledTMOnto));
			double denominator = TMOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getTagledness: " + ex.getMessage());
		}

	}

	public double getAdaptability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getAdaptability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double CBOOntoWeight = 1;
			double DITOntoWeight = 1;
			double RFCOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (CBOOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledCBOOnto))
					+ (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (RFCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledRFCOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = CBOOntoWeight + DITOntoWeight + RFCOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getAdaptability: " + ex.getMessage());
		}

	}

	public double getReplaceability() {

		if (this.state == OquareSubcharacteristicsStates.NOT_CONFIGURED)
			throw new IllegalStateException(
					"No se puede llamar a getReplaceability. El estado del objeto es NOT_CONFIGURED.");

		try {
			double DITOntoWeight = 1;
			double NOCOntoWeight = 1;
			double NOMOntoWeight = 1;
			double WMCOntoWeight = 1;

			double numerator = (DITOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledDITOnto))
					+ (NOCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOCOnto))
					+ (NOMOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledNOMOnto))
					+ (WMCOntoWeight * this.influencedValue(Influences.POSITIVE, this.scaledWMCOnto));
			double denominator = DITOntoWeight + NOCOntoWeight + NOMOntoWeight + WMCOntoWeight;

			return numerator / denominator;
		} catch (IllegalArgumentException ex) {
			registerScaledValuesInTheLog(ex);
			throw new IllegalArgumentException("getReplaceability: " + ex.getMessage());

		}

	}

	private void registerScaledValuesInTheLog(IllegalArgumentException ex) {
		ex.printStackTrace();

		// Metricas básicas

		Logger.getAnonymousLogger().severe("getANOnto" + metrics.getANOnto());
		Logger.getAnonymousLogger().severe("getAROnto" + metrics.getAROnto());
		Logger.getAnonymousLogger().severe("getCBOOnto" + metrics.getCBOOnto());
		Logger.getAnonymousLogger().severe("getCROnto" + metrics.getCROnto());
		Logger.getAnonymousLogger().severe("getDITOnto" + metrics.getDITOnto());
		Logger.getAnonymousLogger().severe("getINROnto" + metrics.getINROnto());
		Logger.getAnonymousLogger().severe("getLCOMOnto" + metrics.getLCOMOnto());
		Logger.getAnonymousLogger().severe("getNACOnto" + metrics.getNACOnto());
		Logger.getAnonymousLogger().severe("getNOCOnto" + metrics.getNOCOnto());
		Logger.getAnonymousLogger().severe("getNOMOnto" + metrics.getNOMOnto());
		Logger.getAnonymousLogger().severe("getRFCOnto" + metrics.getRFCOnto());
		Logger.getAnonymousLogger().severe("getRROnto" + metrics.getRROnto());
		Logger.getAnonymousLogger().severe("getTMOnto" + metrics.getTMOnto());
		Logger.getAnonymousLogger().severe("getWMCOnto" + metrics.getWMCOnto());
		Logger.getAnonymousLogger().severe("getNumeroClases" + metrics.getNumeroClases());
		Logger.getAnonymousLogger().severe("getNumeroClasesHoja" + metrics.getNumeroClasesHoja());
		Logger.getAnonymousLogger().severe("getNumeroPropiedades" + metrics.getNumeroPropiedades());
		Logger.getAnonymousLogger()
				.severe("getSumaPadresDirectosClasesHoja" + metrics.getSumaPadresDirectosClasesHoja());
		Logger.getAnonymousLogger().severe("getSumaPadresDirectosClases" + metrics.getSumaPadresDirectosClases());
		Logger.getAnonymousLogger().severe("getSumaCaminosHojaHastaThing" + metrics.getSumaCaminosHojaHastaThing());
		Logger.getAnonymousLogger().severe("getNumeroCaminosTotales" + metrics.getNumeroCaminosTotales());
		Logger.getAnonymousLogger()
				.severe("getNumeroClasesMasDeUnPadreDirecto" + metrics.getNumeroClasesMasDeUnPadreDirecto());
		Logger.getAnonymousLogger().severe("getNumeroTotalDeInstancias" + metrics.getNumeroTotalDeInstancias());
		Logger.getAnonymousLogger().severe("getSumaRelacionesClase" + metrics.getSumaRelacionesClase());
		Logger.getAnonymousLogger().severe("getSumaRelacionesThing" + metrics.getSumaRelacionesThing());
		Logger.getAnonymousLogger().severe("getSumaAnotaciones" + metrics.getSumaAnotaciones());
		Logger.getAnonymousLogger().severe("getSumaAtributos" + metrics.getSumaAtributos());
		Logger.getAnonymousLogger().severe("getProfundidadMaxima" + metrics.getProfundidadMaxima());

		// Métricas OQuaRE
		Logger.getAnonymousLogger().severe("scaledANOnto: " + scaledANOnto);
		Logger.getAnonymousLogger().severe("scaledAROnto: " + scaledAROnto);
		Logger.getAnonymousLogger().severe("scaledCBOOnto: " + scaledCBOOnto);
		Logger.getAnonymousLogger().severe("scaledCROnto: " + scaledCROnto);
		Logger.getAnonymousLogger().severe("scaledDITOnto: " + scaledDITOnto);
		Logger.getAnonymousLogger().severe("scaledINROnto: " + scaledINROnto);
		Logger.getAnonymousLogger().severe("scaledLCOMOnto: " + scaledLCOMOnto);
		Logger.getAnonymousLogger().severe("scaledNACOnto: " + scaledNACOnto);
		Logger.getAnonymousLogger().severe("scaledNOCOnto: " + scaledNOCOnto);
		Logger.getAnonymousLogger().severe("scaledNOMOnto: " + scaledNOMOnto);
		Logger.getAnonymousLogger().severe("scaledRFCOnto: " + scaledRFCOnto);
		Logger.getAnonymousLogger().severe("scaledRROnto: " + scaledRROnto);
		Logger.getAnonymousLogger().severe("scaledTMOnto: " + scaledTMOnto);
		Logger.getAnonymousLogger().severe("scaledWMCOnto: " + scaledWMCOnto);
		Logger.getAnonymousLogger().severe("scaledConsistency: " + scaledConsistency);
		Logger.getAnonymousLogger().severe("scaledFormalDegree: " + scaledFormalDegree);
	}

}
