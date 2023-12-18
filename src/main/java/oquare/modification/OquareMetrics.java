package oquare.modification;

public class OquareMetrics {

	private OquareBasicMetrics basicMetrics = null;
	
	public OquareMetrics (OquareBasicMetrics basicMetrics) {
		this.basicMetrics = basicMetrics;
	}
	
	public double getANOnto(){
		return (double)basicMetrics.getSumaAnotaciones()
				/(double)basicMetrics.getNumeroClases();
	}
	
	public double getAROnto(){
		return (double)basicMetrics.getSumaAtributos()
				/(double)basicMetrics.getNumeroClases();
	}
	
	public double getCBOOnto(){
		return (double)basicMetrics.getSumaPadresDirectosClases(true) 
				/ (double) (basicMetrics.getNumeroClases()-basicMetrics.getSumaRelacionesThing());
	}
	
	public double getCBOOnto2(){
		return (double)basicMetrics.getSumaPadresDirectosClases(true) 
				/ (double) (basicMetrics.getNumeroClases());
	}
	
	public double getCROnto(){
		return (double)basicMetrics.getNumeroTotalDeInstancias()
				/ (double) basicMetrics.getNumeroClases();
	}
	
	public double getDITOnto(){
		return (double) basicMetrics.getProfundidadMaxima(true);
	}
	
	public double getINROnto(){
		return (double) basicMetrics.getSumaRelacionesClase()
				/((double)basicMetrics.getNumeroClases());
	}
	
	public double getLCOMOnto(){
		return (double) basicMetrics.getSumaLongitudCaminosHojaHastaThing() // getSumaCaminosHojaHastaThing()
				/ (double) basicMetrics.getNumeroCaminosTotales();
	}
	
	public double getNACOnto(){
		return (double) basicMetrics.getSumaPadresDirectosClasesHoja()
				/ (double) basicMetrics.getNumeroClasesHoja();
	}			
	
	public double getNOCOnto(){
		return ((double) basicMetrics.getSumaRelacionesClase())
				/ (double) (basicMetrics.getNumeroClases()-basicMetrics.getNumeroClasesHoja());
	}
	
	public double getNOMOnto(){
		return (double) basicMetrics.getNumeroDeUsosPropiedades() // getNumeroPropiedades() 
				/ (double) basicMetrics.getNumeroClases();
	}

	public double getRFCOnto(){
		return (double)(basicMetrics.getNumeroDeUsosPropiedades() // getNumeroPropiedades() 
				+ basicMetrics.getSumaPadresDirectosClases(true))
				/ (double) (basicMetrics.getNumeroClases()/*-basicMetrics.getSumaRelacionesThing()*/);
		// En la implementación actual faltaría considerar los hijos como clases accessibles. Sin embargo, incluirlo
		// requiere separar RFCOnto en dos métricas diferentes.
	}
	
	public double getPROnto(){
		return (double) basicMetrics.getNumeroDeUsosPropiedades() // getNumeroPropiedades()
				/ (double) (basicMetrics.getSumaRelacionesClase() + basicMetrics.getNumeroDeUsosPropiedades()); // getNumeroPropiedades());//numeroClases);
	}
	
	public double getTMOnto(){
		return (double) basicMetrics.getNumeroClasesMasDeUnPadreDirecto(false)
				/ ((double) basicMetrics.getNumeroClases()-1);
	}
	
	public double getTMOnto2(){
		
		if ( basicMetrics.getNumeroClasesMasDeUnPadreDirecto(false) == 0 ) {
			return 0;
		}
		
		return (double) basicMetrics.getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(false)
				/ (double) basicMetrics.getNumeroClasesMasDeUnPadreDirecto(false);
	}
	
	public double getPOnto() {
		return (double) basicMetrics.getSumaPadresDirectosClases(false) // getNumeroPropiedades()
				/ (double) (basicMetrics.getNumeroClases());		
	}
	
	public double getRROnto(){
		return (double) basicMetrics.getSumaRelacionesClase() // getNumeroPropiedades()
				/ (double) (basicMetrics.getSumaRelacionesClase() + basicMetrics.getNumeroDeUsosPropiedades()); // getNumeroPropiedades());//numeroClases);
	}
	
	public double getWMCOnto(){
		return (double)(basicMetrics.getSumaLongitudCaminosHojaHastaThing() // getNumeroPropiedades()
				//+basicMetrics.getSumaRelacionesClase()
					)
					/ (double) basicMetrics.getNumeroClasesHoja();
	}
	
	public double getWMCOnto2(){
		return (double)(basicMetrics.getNumeroCaminosTotales() // getNumeroPropiedades()
				//+basicMetrics.getSumaRelacionesClase()
					)
					/ (double) basicMetrics.getNumeroClasesHoja();
	}
	
	// GETTERS AND SETTERS
	
	public OquareBasicMetrics getBasicMetrics() {
		return basicMetrics;
	}
	
}
