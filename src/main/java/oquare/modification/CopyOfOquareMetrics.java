package oquare.modification;

import com.hp.hpl.jena.ontology.OntClass;

public class CopyOfOquareMetrics extends oquare.CopyOfOquareMetrics {
	
	private OquareMetrics metrics = null;
	
	@SuppressWarnings("unused")
	private CopyOfOquareMetrics(String ontologia){
		super(ontologia);
	}
	
	public CopyOfOquareMetrics(OquareMetrics metrics) {
		super();
		this.metrics = metrics;
	}
	
	// ENCAPSULATED METHODS
	
	// BASIC METRICS...
	
	@Override
	public int getNumeroClases() {
		return this.metrics.getBasicMetrics().getNumeroClases();
	}

	@Override
	public int getNumeroClasesHoja() {
		return this.metrics.getBasicMetrics().getNumeroClasesHoja();
	}

	@Override
	public int getNumeroPropiedades() {
		return this.metrics.getBasicMetrics().getNumeroDeUsosPropiedades(); // getNumeroPropiedades();
	}

	@Override
	public int getSumaPadresDirectosClasesHoja() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClasesHoja();
	}
	
	@Override
	public int getSumaPadresDirectosClases() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClases(true);
	}
	
	public int getSumaPadreDirectosClasses_Ass () {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClases(false);
	}

	@Override
	public int getSumaCaminosHojaHastaThing() {
		return this.metrics.getBasicMetrics().getSumaLongitudCaminosHojaHastaThing(); // getSumaCaminosHojaHastaThing();
	}

	@Override
	public int getNumeroCaminosTotales() {
		return this.metrics.getBasicMetrics().getNumeroCaminosTotales();
	}

	@Override
	public int getNumeroClasesMasDeUnPadreDirecto() {
		return this.metrics.getBasicMetrics().getNumeroClasesMasDeUnPadreDirecto(true);
	}
	
	public int getNumeroClasesMasDeUnPadreDirecto_Ass() {
		return this.metrics.getBasicMetrics().getNumeroClasesMasDeUnPadreDirecto(false);
	}

	@Override
	public int getNumeroTotalDeInstancias() {
		return this.metrics.getBasicMetrics().getNumeroTotalDeInstancias();
	}

	@Override
	public int getSumaRelacionesClase() {
		return this.metrics.getBasicMetrics().getSumaRelacionesClase();
	}

	@Override
	public int getSumaRelacionesThing() {
		return this.metrics.getBasicMetrics().getSumaRelacionesThing();
	}

	@Override
	public int getSumaAnotaciones() {
		return this.metrics.getBasicMetrics().getSumaAnotaciones();
	}

	@Override
	public int getSumaAtributos() {
		return this.metrics.getBasicMetrics().getSumaAtributos();
	}

	@Override
	public int getProfundidadMaxima() {
		return this.metrics.getBasicMetrics().getProfundidadMaxima(true);
	}
	
	public int getProfundidadMaxima_Ass() {
		return this.metrics.getBasicMetrics().getProfundidadMaxima(false);
	}
	
	public int getNumberOfCycles_Ass() {
		return this.metrics.getBasicMetrics().getNumberOfCycles(false);
	}
	
	public int getNumberOfCycles_Inf() {
		return this.metrics.getBasicMetrics().getNumberOfCycles(true);
	}
	
	public int getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(false);
	}
	
	public int getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(true);
	}

	// OQUARE METRICS
	
	@Override
	public double getANOnto(){
		return this.metrics.getANOnto();
	}
	
	@Override
	public double getAROnto(){
		return this.metrics.getAROnto();
	}
	
	@Override
	public double getCBOOnto(){
		return this.metrics.getCBOOnto();
	}
	
	@Override
	public double getCROnto(){
		return this.metrics.getCROnto();
	}
	
	@Override
	public double getDITOnto(){
		return this.metrics.getDITOnto();
	}
	
	@Override
	public double getINROnto(){
		return this.metrics.getINROnto();
	}
	
	@Override
	public double getLCOMOnto(){
		return this.metrics.getLCOMOnto();
	}
	
	@Override
	public double getNACOnto(){
		return this.metrics.getNACOnto();
	}			
	
	@Override
	public double getNOCOnto(){
		return this.metrics.getNOCOnto();			
	}
	
	@Override
	public double getNOMOnto(){
		return this.metrics.getNOMOnto();
	}

	@Override
	public double getRFCOnto(){
		return this.metrics.getRFCOnto();
	}
	
	@Override
	public double getRROnto(){
		return this.metrics.getRROnto();
	}
	
	@Override
	public double getTMOnto(){
		return this.metrics.getTMOnto();
	}
	
	@Override
	public double getWMCOnto(){
		return this.metrics.getWMCOnto();
	}

	// OQUARE METRICS NEW

	public double getCBOnto2() {
		return this.metrics.getCBOOnto2();
	}
	
	public double getPROnto () {
		return this.metrics.getPROnto();
	}
			
	public double getTMOnto2 () {
		return this.metrics.getTMOnto2();
	}

	public double getPOnto () {
		return this.metrics.getPOnto();
	}

	public double getWMCOnto2 () {
		return this.metrics.getWMCOnto2();
	}	
	
	// HIDDEN METHODS
	
	@Override
	public void BuscadorCaminos(OntClass nodo)
	{
		throw new IllegalStateException("The method \"BuscadorCaminos\" can not be invoked.");
	}
	
	@Override
	public void BuscadorProfundidad(OntClass nodo, int profundidad)
	{
		throw new IllegalStateException("The method \"BuscadorCaminos\" can not be invoked.");
	}
	
}