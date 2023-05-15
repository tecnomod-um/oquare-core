package oquare.modification;

import static org.junit.Assert.*;
import oquare.CopyOfOquareMetrics;

import org.junit.Test;

public class Test1_CopyOfOquareMetrics_vs_NewOquareMetrics {

	public final static String JENA_FILE_PREFIX = "file:";
	
	@Test
	public void test_Pizza() {
		
		// STEP 1: create a new object that calculate the OquareMetrics
		OquareBasicMetrics_Jena oquareBasicMetricsJena = new OquareBasicMetrics_Jena(JENA_FILE_PREFIX+Test2_CompareBasicMetrics_Jena_vs_Owlapi.pizzaOntology.getAbsolutePath());
		OquareMetrics newOquareMetrics = new OquareMetrics(oquareBasicMetricsJena);
		String newDsc = "New implem.     ";
		
		// STEP 2: create an object using the original implementation from Astrid
		CopyOfOquareMetrics copyOfOQquareMetrics = new CopyOfOquareMetrics(JENA_FILE_PREFIX+Test2_CompareBasicMetrics_Jena_vs_Owlapi.pizzaOntology.getAbsolutePath());
		String orgDsc = "Original implem.";
		
		// STEP 3: compare the basic metrics
		validate("getNumeroClases", newDsc, newOquareMetrics.getBasicMetrics().getNumeroClases(), orgDsc, copyOfOQquareMetrics.getNumeroClases());
		validate("getNumeroClasesHoja", newDsc, newOquareMetrics.getBasicMetrics().getNumeroClasesHoja(), orgDsc, copyOfOQquareMetrics.getNumeroClasesHoja());
		validate("getNumeroDeUsosPropiedades", newDsc, newOquareMetrics.getBasicMetrics().getNumeroDeUsosPropiedades(), orgDsc, copyOfOQquareMetrics.getNumeroPropiedades());
		validate("getSumaPadresDirectosClasesHoja", newDsc, newOquareMetrics.getBasicMetrics().getSumaPadresDirectosClasesHoja(), orgDsc, copyOfOQquareMetrics.getSumaPadresDirectosClasesHoja());
		validate("getSumaPadresDirectosClases", newDsc, newOquareMetrics.getBasicMetrics().getSumaPadresDirectosClases(true), orgDsc, copyOfOQquareMetrics.getSumaPadresDirectosClases());
		validate("getSumaLongitudCaminosHojaHastaThing", newDsc, newOquareMetrics.getBasicMetrics().getSumaLongitudCaminosHojaHastaThing(), orgDsc, copyOfOQquareMetrics.getSumaCaminosHojaHastaThing());
		validate("getNumeroCaminosTotales", newDsc, newOquareMetrics.getBasicMetrics().getNumeroCaminosTotales(), orgDsc, copyOfOQquareMetrics.getNumeroCaminosTotales());
		validate("getNumeroClasesMasDeUnPadreDirecto", newDsc, newOquareMetrics.getBasicMetrics().getNumeroClasesMasDeUnPadreDirecto(true), orgDsc, copyOfOQquareMetrics.getNumeroClasesMasDeUnPadreDirecto());
		validate("getNumeroTotalDeInstancias", newDsc, newOquareMetrics.getBasicMetrics().getNumeroTotalDeInstancias(), orgDsc, copyOfOQquareMetrics.getNumeroTotalDeInstancias());
		validate("getSumaRelacionesClase", newDsc, newOquareMetrics.getBasicMetrics().getSumaRelacionesClase(), orgDsc, copyOfOQquareMetrics.getSumaRelacionesClase());
		validate("getSumaRelacionesThing", newDsc, newOquareMetrics.getBasicMetrics().getSumaRelacionesThing(), orgDsc, copyOfOQquareMetrics.getSumaRelacionesThing());
		validate("getSumaAnotaciones", newDsc, newOquareMetrics.getBasicMetrics().getSumaAnotaciones(), orgDsc, copyOfOQquareMetrics.getSumaAnotaciones());
		validate("getSumaAtributos", newDsc, newOquareMetrics.getBasicMetrics().getSumaAtributos(), orgDsc, copyOfOQquareMetrics.getSumaAtributos());
		validate("getProfundidadMaxima", newDsc, newOquareMetrics.getBasicMetrics().getProfundidadMaxima(true), orgDsc, copyOfOQquareMetrics.getProfundidadMaxima());
		validate("getProfundidadMaxima", newDsc, newOquareMetrics.getBasicMetrics().getProfundidadMaxima(true), orgDsc, copyOfOQquareMetrics.getProfundidadMaxima());
		
		// STEP 4: compare the complex metrics
		validate("getANOnto", newDsc, newOquareMetrics.getANOnto(), orgDsc, copyOfOQquareMetrics.getANOnto());
		validate("getAROnto", newDsc, newOquareMetrics.getAROnto(), orgDsc, copyOfOQquareMetrics.getAROnto());
		validate("getCBOOnto", newDsc, newOquareMetrics.getCBOOnto(), orgDsc, copyOfOQquareMetrics.getCBOOnto());
		validate("getCROnto", newDsc, newOquareMetrics.getCROnto(), orgDsc, copyOfOQquareMetrics.getCROnto());		
		validate("getDITOnto", newDsc, newOquareMetrics.getDITOnto(), orgDsc, copyOfOQquareMetrics.getDITOnto());
		validate("getINROnto", newDsc, newOquareMetrics.getINROnto(), orgDsc, copyOfOQquareMetrics.getINROnto());
		validate("getLCOMOnto", newDsc, newOquareMetrics.getLCOMOnto(), orgDsc, copyOfOQquareMetrics.getLCOMOnto());
		validate("getNACOnto", newDsc, newOquareMetrics.getNACOnto(), orgDsc, copyOfOQquareMetrics.getNACOnto());
		validate("getNOCOnto", newDsc, newOquareMetrics.getNOCOnto(), orgDsc, copyOfOQquareMetrics.getNOCOnto());
		validate("getNOMOnto", newDsc, newOquareMetrics.getNOMOnto(), orgDsc, copyOfOQquareMetrics.getNOMOnto());
		validate("getRFCOnto", newDsc, newOquareMetrics.getRFCOnto(), orgDsc, copyOfOQquareMetrics.getRFCOnto());
		validate("getRROnto", newDsc, newOquareMetrics.getRROnto(), orgDsc, copyOfOQquareMetrics.getRROnto());
		validate("getTMOnto", newDsc, newOquareMetrics.getTMOnto(), orgDsc, copyOfOQquareMetrics.getTMOnto());
		validate("getWMCOnto", newDsc, newOquareMetrics.getWMCOnto(), orgDsc, copyOfOQquareMetrics.getWMCOnto());
		
	}

	public static void validate ( String desc, String v1Desc, int v1, String v2Desc, int v2 ) {
		System.out.println(desc);
		System.out.println("\t"+v1Desc+": "+v1);
		System.out.println("\t"+v2Desc+": "+v2);
		assertEquals(v1, v2, 0);
	}
	
	public static void validate ( String desc, String v1Desc, double v1, String v2Desc, double v2 ) {
		System.out.println(desc);
		System.out.println("\t"+v1Desc+": "+v1);
		System.out.println("\t"+v2Desc+": "+v2);
		assertEquals(v1, v2, 0);
	}
	
}
