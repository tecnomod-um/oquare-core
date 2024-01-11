package oquare;


public class CopyOfOquareMetrics {
	
	private OquareMetrics metrics = null;
	
	public CopyOfOquareMetrics(OquareMetrics metrics) {
		super();
		this.metrics = metrics;
	}
	
	// ENCAPSULATED METHODS
	
	// BASIC METRICS...
	
	
	public int getNumeroClases() {
		return this.metrics.getBasicMetrics().getNumeroClases();
	}

	
	public int getNumeroClasesHoja() {
		return this.metrics.getBasicMetrics().getNumeroClasesHoja();
	}

	
	public int getNumeroPropiedades() {
		return this.metrics.getBasicMetrics().getNumeroDeUsosPropiedades(); // getNumeroPropiedades();
	}

	
	public int getSumaPadresDirectosClasesHoja() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClasesHoja();
	}
	
	
	public int getSumaPadresDirectosClases() {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClases(true);
	}
	
	public int getSumaPadreDirectosClasses_Ass () {
		return this.metrics.getBasicMetrics().getSumaPadresDirectosClases(false);
	}

	
	public int getSumaCaminosHojaHastaThing() {
		return this.metrics.getBasicMetrics().getSumaLongitudCaminosHojaHastaThing(); // getSumaCaminosHojaHastaThing();
	}

	
	public int getNumeroCaminosTotales() {
		return this.metrics.getBasicMetrics().getNumeroCaminosTotales();
	}

	
	public int getNumeroClasesMasDeUnPadreDirecto() {
		return this.metrics.getBasicMetrics().getNumeroClasesMasDeUnPadreDirecto(true);
	}
	
	public int getNumeroClasesMasDeUnPadreDirecto_Ass() {
		return this.metrics.getBasicMetrics().getNumeroClasesMasDeUnPadreDirecto(false);
	}

	
	public int getNumeroTotalDeInstancias() {
		return this.metrics.getBasicMetrics().getNumeroTotalDeInstancias();
	}

	
	public int getSumaRelacionesClase() {
		return this.metrics.getBasicMetrics().getSumaRelacionesClase();
	}

	
	public int getSumaRelacionesThing() {
		return this.metrics.getBasicMetrics().getSumaRelacionesThing();
	}

	
	public int getSumaAnotaciones() {
		return this.metrics.getBasicMetrics().getSumaAnotaciones();
	}

	
	public int getSumaAtributos() {
		return this.metrics.getBasicMetrics().getSumaAtributos();
	}

	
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
	
	
	public double getANOnto(){
		return this.metrics.getANOnto();
	}
	
	
	public double getAROnto(){
		return this.metrics.getAROnto();
	}
	
	
	public double getCBOOnto(){
		return this.metrics.getCBOOnto();
	}
	
	
	public double getCROnto(){
		return this.metrics.getCROnto();
	}
	
	
	public double getDITOnto(){
		return this.metrics.getDITOnto();
	}
	
	
	public double getINROnto(){
		return this.metrics.getINROnto();
	}
	
	
	public double getLCOMOnto(){
		return this.metrics.getLCOMOnto();
	}
	
	
	public double getNACOnto(){
		return this.metrics.getNACOnto();
	}			
	
	
	public double getNOCOnto(){
		return this.metrics.getNOCOnto();			
	}
	
	
	public double getNOMOnto(){
		return this.metrics.getNOMOnto();
	}

	
	public double getRFCOnto(){
		return this.metrics.getRFCOnto();
	}
	
	
	public double getRROnto(){
		return this.metrics.getRROnto();
	}
	
	
	public double getTMOnto(){
		return this.metrics.getTMOnto();
	}
	
	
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
		
}