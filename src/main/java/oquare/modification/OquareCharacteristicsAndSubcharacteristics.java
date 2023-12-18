package oquare.modification;

import java.io.File;
import java.util.Enumeration;
import java.util.List;

import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import oquare.OquareSubcharacteristicsStates;
import um.gwt.shared.oquare.astrid.Scale;
import um.gwt.shared.oquare.astrid.Interval;
import um.gwt.shared.oquare.astrid.EndpointStates;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class OquareCharacteristicsAndSubcharacteristics extends oquare.OquareSubcharacteristics {

	// ESCALAS NUEVAS
	protected Scale scale09;

	// METRICAS NUEVAS...
	private double scaledCBOnto2;
	private double scaledPROnto;
	private double scaledTMOnto2;
	private double scaledPOnto;
	private double scaledWMCOnto2;

	// OTROS ELEMENTOS

	private OquareBasicMetrics basicMetrics = null;
	private OquareScaleConfiguration scaleConfiguration = null;

	public OquareCharacteristicsAndSubcharacteristics() {
		super();

		this.scale09 = new Scale(new Interval(EndpointStates.OPEN, 0.40),
				new Interval(EndpointStates.OPEN, 0.30, 0.40, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.20, 0.30, EndpointStates.CLOSED),
				new Interval(EndpointStates.OPEN, 0.10, 0.20, EndpointStates.CLOSED),
				new Interval(EndpointStates.CLOSED, 0, 0.10, EndpointStates.CLOSED));

	}

	public OquareCharacteristicsAndSubcharacteristics(OquareScaleConfiguration scaleConfiguration,
			TypeOfProcessing processing, File ontology, ReasonerType reasonerType, List<String> inferenceType)
					throws OWLOntologyCreationException, ReasonerException {
		this();

		// Calculate basic metrics
		calculateOquareMetrics(processing, ontology, reasonerType, inferenceType);

		// Calculate the models
		this.scaleConfiguration = scaleConfiguration;
		scaleOquareMetrics(this.scaleConfiguration);

	}

	public OquareCharacteristicsAndSubcharacteristics(TypeOfProcessing processing, File ontology,
			ReasonerType reasonerType, List<String> inferenceType)
					throws OWLOntologyCreationException, ReasonerException {
		this();

		// Calculate basic metrics
		calculateOquareMetrics(processing, ontology, reasonerType, inferenceType);
		// Calculate the models
		this.scaleConfiguration = getDefaultScaleConfiguration();
		scaleOquareMetrics(this.scaleConfiguration);
	}

	// METHODS USED BY THE CONSTRUCTORS

	private void calculateOquareMetrics(TypeOfProcessing processing, File ontology, ReasonerType reasonerType,
			List<String> inferenceType) throws OWLOntologyCreationException, ReasonerException {
		if (this.state == OquareSubcharacteristicsStates.CONFIGURED)
			throw new IllegalStateException("No se puede llamar a setOntology. El estado del objeto es CONFIGURED.");

		if (processing == TypeOfProcessing.JENA) {
			basicMetrics = new OquareBasicMetrics_Jena("file:" + ontology.getAbsolutePath());
		} else if (processing == TypeOfProcessing.OWLAPI) {
			basicMetrics = new OquareBasicMetrics_OwlApi(ontology.getAbsolutePath(), reasonerType, inferenceType);
		}

		if (basicMetrics == null) {
			throw new IllegalStateException(
					"The type of processing must be " + TypeOfProcessing.JENA + " or " + TypeOfProcessing.OWLAPI);
		}

		// Create object with OQuare metrics
		OquareMetrics metrics = new OquareMetrics(basicMetrics);

		// Calculate oquare metric
		this.metrics = new oquare.modification.CopyOfOquareMetrics(metrics);
	}

	private void scaleOquareMetrics(OquareScaleConfiguration scaConfig) {
		// this.scaledANOnto = scale05.getScaledValue(metrics.getANOnto());
		this.scaledANOnto = scaConfig.getScale("ANOnto").getScaledValue(metrics.getANOnto());
		// this.scaledAROnto = scale05.getScaledValue(metrics.getAROnto());
		this.scaledAROnto = scaConfig.getScale("AROnto").getScaledValue(metrics.getAROnto());
		// this.scaledCBOOnto = scale03.getScaledValue(metrics.getCBOOnto());
		this.scaledCBOOnto = scaConfig.getScale("CBOOnto").getScaledValue(metrics.getCBOOnto());
		// this.scaledCROnto = scale05.getScaledValue(metrics.getCROnto());
		this.scaledCROnto = scaConfig.getScale("CROnto").getScaledValue(metrics.getCROnto());
		// this.scaledDITOnto = scale03.getScaledValue(metrics.getDITOnto());
		this.scaledDITOnto = scaConfig.getScale("DITOnto").getScaledValue(metrics.getDITOnto());
		// this.scaledINROnto = scale05.getScaledValue(metrics.getINROnto());
		this.scaledINROnto = scaConfig.getScale("INROnto").getScaledValue(metrics.getINROnto());
		// this.scaledLCOMOnto = scale01.getScaledValue(metrics.getLCOMOnto());
		this.scaledLCOMOnto = scaConfig.getScale("LCOMOnto").getScaledValue(metrics.getLCOMOnto());
		// this.scaledNACOnto = scale03.getScaledValue(metrics.getNACOnto());
		this.scaledNACOnto = scaConfig.getScale("NACOnto").getScaledValue(metrics.getNACOnto());
		// this.scaledNOCOnto = scale04.getScaledValue(metrics.getNOCOnto());
		this.scaledNOCOnto = scaConfig.getScale("NOCOnto").getScaledValue(metrics.getNOCOnto());
		// this.scaledNOMOnto = scale01.getScaledValue(metrics.getNOMOnto());
		this.scaledNOMOnto = scaConfig.getScale("NOMOnto").getScaledValue(metrics.getNOMOnto());
		// this.scaledRFCOnto = scale04.getScaledValue(metrics.getRFCOnto());
		this.scaledRFCOnto = scaConfig.getScale("RFCOnto").getScaledValue(metrics.getRFCOnto());
		// this.scaledRROnto = scale05.getScaledValue(metrics.getRROnto());
		this.scaledRROnto = scaConfig.getScale("RROnto").getScaledValue(metrics.getRROnto());
		// this.scaledTMOnto = scale03.getScaledValue(metrics.getTMOnto());
		this.scaledTMOnto = scaConfig.getScale("TMOnto").getScaledValue(metrics.getTMOnto());
		// this.scaledWMCOnto = scale02.getScaledValue(metrics.getWMCOnto());
		this.scaledWMCOnto = scaConfig.getScale("WMCOnto").getScaledValue(metrics.getWMCOnto());
		// this.scaledConsistency = scale07.getScaledValue(1);
		this.scaledConsistency = scaConfig.getScale("Consistency").getScaledValue(1);
		// this.scaledFormalDegree = scale06.getScaledValue(1);
		this.scaledFormalDegree = scaConfig.getScale("FormalDegree").getScaledValue(1);

		// NUEVAS
		if (metrics instanceof oquare.modification.CopyOfOquareMetrics) {
			this.scaledCBOnto2 = scaConfig.getScale("CBOnto2")
					.getScaledValue(1 / ((oquare.modification.CopyOfOquareMetrics) metrics).getCBOnto2());
			this.scaledPROnto = scaConfig.getScale("PROnto")
					.getScaledValue(((oquare.modification.CopyOfOquareMetrics) metrics).getPROnto());
			this.scaledTMOnto2 = scaConfig.getScale("TMOnto2")
					.getScaledValue(1 / ((oquare.modification.CopyOfOquareMetrics) metrics).getTMOnto2());
			this.scaledPOnto = scaConfig.getScale("POnto")
					.getScaledValue(1 / ((oquare.modification.CopyOfOquareMetrics) metrics).getPOnto());
			this.scaledWMCOnto2 = scaConfig.getScale("WMCOnto2")
					.getScaledValue(1 / ((oquare.modification.CopyOfOquareMetrics) metrics).getWMCOnto2());
			// TODO arreglar lo de las escalas
		}

		this.state = OquareSubcharacteristicsStates.CONFIGURED;
	}

	// GETTERS AND SETTERS

	public OquareBasicMetrics getBasicMetrics() {
		return basicMetrics;
	}

	public OquareScaleConfiguration getScaleConfiguration() {
		return scaleConfiguration;
	}

	public double getScaledCBOnto2() {
		return scaledCBOnto2;
	}

	public double getScaledPROnto() {
		return scaledPROnto;
	}

	public double getScaledTMOnto2() {
		return scaledTMOnto2;
	}

	public double getScaledPOnto() {
		return scaledPOnto;
	}

	public double getScaledWMCOnto2() {
		return scaledWMCOnto2;
	}

	// OTHER METHODS

	public OquareScaleConfiguration getDefaultScaleConfiguration() {
		OquareScaleConfiguration scaleConfig = new OquareScaleConfiguration();
		scaleConfig.linkScale2OquareMetric("ANOnto", scale05);
		scaleConfig.linkScale2OquareMetric("AROnto", scale05);
		scaleConfig.linkScale2OquareMetric("CBOOnto", scale03);
		scaleConfig.linkScale2OquareMetric("CROnto", scale05);
		scaleConfig.linkScale2OquareMetric("DITOnto", scale03);
		scaleConfig.linkScale2OquareMetric("INROnto", scale05);
		scaleConfig.linkScale2OquareMetric("LCOMOnto", scale01);
		scaleConfig.linkScale2OquareMetric("NACOnto", scale03);
		scaleConfig.linkScale2OquareMetric("NOCOnto", scale04);
		scaleConfig.linkScale2OquareMetric("NOMOnto", scale01);
		scaleConfig.linkScale2OquareMetric("RFCOnto", scale04);
		scaleConfig.linkScale2OquareMetric("RROnto", scale05);
		scaleConfig.linkScale2OquareMetric("WMCOnto", scale02);
		scaleConfig.linkScale2OquareMetric("Consistency", scale07);
		scaleConfig.linkScale2OquareMetric("FormalDegree", scale06);

		// MODIFICADAS
		scaleConfig.linkScale2OquareMetric("TMOnto", scale09);

		// NUEVAS
		scaleConfig.linkScale2OquareMetric("PROnto", scale05);
		scaleConfig.linkScale2OquareMetric("TMOnto2", scale05);
		scaleConfig.linkScale2OquareMetric("WMCOnto2", scale05);
		scaleConfig.linkScale2OquareMetric("CBOnto2", scale05);
		scaleConfig.linkScale2OquareMetric("POnto", scale05);

		return scaleConfig;
	}

}
