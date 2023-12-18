package oquare.modification;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class JenaMetricJustification {

	public Map<String, List<String>> sumaRelacionesClase = null;
	public List<String> clasesMasDeUnPadreDirecto = null;
	public Map<String, List<String>> padredDirectosClases = null;
	public List<String> propiedades = null;
	public List<String> instancias = null;
	
	public JenaMetricJustification () {
		this.sumaRelacionesClase = new HashMap<String, List<String>>();
		this.clasesMasDeUnPadreDirecto = new LinkedList<String>();
		this.padredDirectosClases = new HashMap<String, List<String>>();
		this.propiedades = new LinkedList<String>();
		this.instancias = new LinkedList<String>();
	}

	// MÉTHOD THAT GENERATE THE STRING
	
	public String getSumaRelacionesClaseStr (int metricValue) {
		String result = "";
		result += "MetricValue: "+metricValue+"\n";
		result += "\n";
		
		int count = 1;
		for ( String key : sumaRelacionesClase.keySet()) {
			result += key+"\n";
			for ( String hijo : sumaRelacionesClase.get(key)) {
				result += "\tRel. clase "+count+": "+hijo+"\n";
				count++;
			}
		}
		
		return result;
	}
	
	public String getNumeroClasesMasDeUnPadreDirectoStr( int metricValue) {
		String result = "";
		result += "MetricValue (InInferredModel=true): "+metricValue+"\n";
		result += "\n";
		
		int count = 1;
		for ( String value : clasesMasDeUnPadreDirecto ) {
			result += "Clase hijo "+count+":"+"\n";
			result += value+"\n";
			count++;
		}
		
		return result;
	}
	
	public String getSumaPadresDirectosClasesStr (int metricValue) {
		String result = "";
		result += "MetricValue: "+metricValue+"\n";
		result += "\n";
		
		int count = 1;
		for ( String key : padredDirectosClases.keySet()) {
			result += "Clase hija: "+key+"\n";
			for ( String hijo : padredDirectosClases.get(key)) {
				result += "\tPadre directo "+count+": "+hijo+"\n";
				count++;
			}
		}
		
		return result;
	}
	
	public String getNumeroDeUsosPropiedadesStr( int metricValue) {
		String result = "";
		result += "MetricValue (InInferredModel=true): "+metricValue+"\n";
		result += "\n";
		
		int count = 1;
		for ( String value : propiedades ) {
			result += "Uso "+count+":"+value+"\n";
			count++;
		}
		
		return result;
	}
	
	public String getNumeroTotalDeInstanciasStr( int metricValue) {
		String result = "";
		result += "MetricValue (InInferredModel=true): "+metricValue+"\n";
		result += "\n";
		
		int count = 1;
		for ( String value : instancias ) {
			result += "Instancia "+count+":"+value+"\n";
			count++;
		}
		
		return result;
	}
	
}
