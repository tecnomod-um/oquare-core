package oquare.modification;


public interface OquareBasicMetrics {
	// Métricas no jerárquicas
	public int getNumeroClases();
	public int getNumeroTotalDeInstancias();
	public int getSumaAnotaciones();
	public int getNumeroDeUsosPropiedades(); // getNumeroPropiedades();
	public int getNumeroClasesDefinidas();
	public int getNumeroClasesDisjuntas();
	
	// Métricas jerárquicas
	public int getNumeroClasesHoja();
	public int getSumaPadresDirectosClasesHoja();
	public int getSumaPadresDirectosClases(Boolean inInferredModel);
	public int getNumeroClasesMasDeUnPadreDirecto(Boolean inInferredModel);
	public int getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(Boolean inInferredModel);
	public int getSumaRelacionesClase();
	public int getSumaRelacionesThing();
	public int getSumaAtributos();
	
	// Métricas jerárquicas que trabajan con caminos
	public int getNumeroCaminosTotales();
	public int getSumaLongitudCaminosHojaHastaThing(); // getSumaCaminosHojaHastaThing();
	public int getProfundidadMaxima(Boolean inInferredModel);
	public int getNumberOfCycles(Boolean inInferredModel);
}

