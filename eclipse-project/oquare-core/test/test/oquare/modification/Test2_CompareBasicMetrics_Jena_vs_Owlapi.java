package oquare.modification;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import oquare.owlapi.Test_LoadDefaultTestOntologies;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.library.poi.Array;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.poi.Array.ArrayType;
import um.library.resources.ResourceInJarAsFile;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class Test2_CompareBasicMetrics_Jena_vs_Owlapi {

	public static final Integer MAX_DEPTH = 1000;
	public static final File pizzaOntology = ResourceInJarAsFile.getResource(Test_LoadDefaultTestOntologies.PIZZA_ONTOLOGY_RESOURCE_PATH);
	public static final File denditricOntology = ResourceInJarAsFile.getResource(Test_LoadDefaultTestOntologies.DEDRITIC_CELL_ONTOLOGY_RESOURCE_PATH);

	public static OquareBasicMetrics_Jena mJena;
	public static OquareBasicMetrics_OwlApi mOwlapi;
	
	@BeforeClass
	public static void oneTimeSetUp () throws Exception {
		mJena = new OquareBasicMetrics_Jena("file://"+pizzaOntology.getAbsolutePath());
		ArrayList<String> tipos = new ArrayList<String>();
		tipos.add("CLASS_ASSERTIONS");
		tipos.add("CLASS_HIERARCHY");
		tipos.add("DATA_PROPERTY_ASSERTIONS");
		tipos.add("DATA_PROPERTY_HIERARCHY");
		tipos.add("DIFFERENT_INDIVIDUALS");
		tipos.add("DISJOINT_CLASSES");
		tipos.add("OBJECT_PROPERTY_ASSERTIONS");
		tipos.add("OBJECT_PROPERTY_HIERARCHY");
		tipos.add("SAME_INDIVIDUAL");
		mOwlapi = new OquareBasicMetrics_OwlApi(pizzaOntology.getAbsolutePath(), ReasonerType.HERMIT, tipos);
	}
	
	
	@Test
	public void test_pizza() throws OWLOntologyCreationException, IOException {

		// Create the output directory to store additional information
		File outputDir = File.createTempFile("OquareJenaVsOwlApi", "_EXTENDED_RESULTS.PIZZA");
		if (outputDir.delete()) {
			outputDir.mkdir();
			// Execute the process
			processs(pizzaOntology, outputDir);
		} else {
			assertTrue(false);
		}

	}

	/*@Test
	public void test_dendritic() throws OWLOntologyCreationException,
			IOException {

		// Create the output directory to store additional information
		File outputDir = File.createTempFile("OquareJenaVsOwlApi", "_EXTENDED_RESULTS.DENDETRIC");
		if (outputDir.delete()) {
			outputDir.mkdir();
			// Execute the process
			processs(denditricOntology, outputDir);
		} else {
			assertTrue(false);
		}

	}*/

	public void processs(File ontology, File outputDir)
			throws OWLOntologyCreationException, IOException {

		// STEP 3: create an excel with the comparison
		Book book = new Book();
		
		// STEP 3.1: create the 1st sheet
		createExcelSheet1(book, mJena, mOwlapi);
		
		// STEP 3.2: create the 2nd sheet
		createExcelSheet2(book, mJena, mOwlapi);
		
		// STE 3.3: create 3rd sheet
		createExcelSheet3(book, mJena, mOwlapi);
		
		// STEP 4: save the Excel file
		File excelOutputDir = new File(outputDir.getAbsolutePath()+File.separator+"excelWithComparison.xlsx");
		book.saveAsExcelFile(excelOutputDir);
		
		// STEP 5: save independent files for each basic metric
		saveDetailedFiles_Jena(outputDir, mJena);
		saveDetailedFiles_OwlApi(outputDir, mOwlapi);

		// STEP 6: show information
		System.out.println("Comparision of OQuare Basic metrics in Jena and OWL API...");
		System.out.println("");
		System.out.println("Information saved in: "+outputDir.getAbsolutePath());
		System.out.println();
		
	}

	public static boolean compareTwoDoubleMetrics(String description,
			String d1Desc, double v1, String d2Desc, double v2, double delta) {
		System.out.println("Metric (" + description + "):");
		System.out.println("\tv1 " + d1Desc + ": " + v1);
		System.out.println("\tv2 " + d2Desc + ": " + v2);
		// assertEquals(v1, v2, delta);
		return true;
	}

	public static void saveInfo(File outputDir, String fileName, String content)
			throws IOException {
		File outputFile = new File(outputDir.getAbsolutePath() + File.separator
				+ fileName);
		PrintWriter writer = new PrintWriter(outputFile, "UTF-8");
		writer.print(content);
		writer.close();
	}
	
	private void createExcelSheet1 (Book book, OquareBasicMetrics_Jena mJena, OquareBasicMetrics_OwlApi mOwlapi) {
		Matrix matrixMetricasNoJerarquicas = new Matrix(book, "Métricas no jerárquicas");
		Array titles1 = new Array(ArrayType.ROW);
		titles1.add("");
		titles1.add("Jena");
		titles1.add("OWL API");
		Array nClases = new Array(ArrayType.ROW);
		nClases.add("Nº de clases");
		nClases.add(mJena.getNumeroClases());
		nClases.add(mOwlapi.getNumeroClases());
		Array nInstancias = new Array(ArrayType.ROW);
		nInstancias.add("Nº total de instancias");
		nInstancias.add(mJena.getNumeroTotalDeInstancias());
		nInstancias.add(mOwlapi.getNumeroTotalDeInstancias());
		Array sumAnotaciones = new Array(ArrayType.ROW);
		sumAnotaciones.add("Suma anotaciones");
		sumAnotaciones.add(mJena.getSumaAnotaciones());
		sumAnotaciones.add(mOwlapi.getSumaAnotaciones());
		Array nUsosProp = new Array(ArrayType.ROW);
		nUsosProp.add("Nº de usos de las propiedades");
		nUsosProp.add(mJena.getNumeroDeUsosPropiedades());
		nUsosProp.add(mOwlapi.getNumeroDeUsosPropiedades());
		Array nClasesDefinidas = new Array(ArrayType.ROW);
		nClasesDefinidas.add("Nº de clases definidas");
		nClasesDefinidas.add(mJena.getNumeroClasesDefinidas());
		nClasesDefinidas.add(mOwlapi.getNumeroClasesDefinidas());
		Array nClasesDisjuntas = new Array(ArrayType.ROW);
		nClasesDisjuntas.add("Nº de clases disjuntas");
		nClasesDisjuntas.add(mJena.getNumeroClasesDisjuntas());
		nClasesDisjuntas.add(mOwlapi.getNumeroClasesDisjuntas());
		// Add the rows to the excel object
		matrixMetricasNoJerarquicas.add(titles1);
		matrixMetricasNoJerarquicas.add(nClases);
		matrixMetricasNoJerarquicas.add(nInstancias);
		matrixMetricasNoJerarquicas.add(sumAnotaciones);
		matrixMetricasNoJerarquicas.add(nUsosProp);
		matrixMetricasNoJerarquicas.add(nClasesDefinidas);
		matrixMetricasNoJerarquicas.add(nClasesDisjuntas);
	}

	private void createExcelSheet2 (Book book, OquareBasicMetrics_Jena mJena, OquareBasicMetrics_OwlApi mOwlapi) {
		Matrix matrixMetricasJerarquicas = new Matrix(book, "Métricas jerárquicas");
		Array titles2 = new Array(ArrayType.ROW);
		titles2.add("");
		titles2.add("");
		titles2.add("Jena");
		titles2.add("OWL API");
		Array nClasesHoja = new Array(ArrayType.ROW);
		nClasesHoja.add("Nº de clases hoja");
		nClasesHoja.add("Inf.");
		nClasesHoja.add(mJena.getNumeroClasesHoja());
		nClasesHoja.add(mOwlapi.getNumeroClasesHoja());
		Array sumaPadresDirectosHojas = new Array(ArrayType.ROW);
		sumaPadresDirectosHojas.add("Suma de padres directos de clases hoja");
		sumaPadresDirectosHojas.add("Inf.");
		sumaPadresDirectosHojas.add(mJena.getSumaPadresDirectosClasesHoja());
		sumaPadresDirectosHojas.add(mOwlapi.getSumaPadresDirectosClasesHoja());
		Array sumaPadresDirectosClases_Ass = new Array(ArrayType.ROW);
		sumaPadresDirectosClases_Ass.add("Suma de padres directos de clases");
		sumaPadresDirectosClases_Ass.add("Ass.");
		sumaPadresDirectosClases_Ass.add(mJena.getSumaPadresDirectosClases(false));
		sumaPadresDirectosClases_Ass.add(mOwlapi.getSumaPadresDirectosClases(false));
		Array sumaPadresDirectosClases_Inf = new Array(ArrayType.ROW);
		sumaPadresDirectosClases_Inf.add("");
		sumaPadresDirectosClases_Inf.add("Inf.");
		sumaPadresDirectosClases_Inf.add(mJena.getSumaPadresDirectosClases(true));
		sumaPadresDirectosClases_Inf.add(mOwlapi.getSumaPadresDirectosClases(true));
		Array nClasesMasUnPadreDirecto_Ass = new Array(ArrayType.ROW);
		nClasesMasUnPadreDirecto_Ass.add("Nº de clases con más de un padre directo");
		nClasesMasUnPadreDirecto_Ass.add("Ass.");
		nClasesMasUnPadreDirecto_Ass.add(mJena.getNumeroClasesMasDeUnPadreDirecto(false));
		nClasesMasUnPadreDirecto_Ass.add(mOwlapi.getNumeroClasesMasDeUnPadreDirecto(false));
		Array nClasesMasUnPadreDirecto_Inf = new Array(ArrayType.ROW);
		nClasesMasUnPadreDirecto_Inf.add("");
		nClasesMasUnPadreDirecto_Inf.add("Inf.");
		nClasesMasUnPadreDirecto_Inf.add(mJena.getNumeroClasesMasDeUnPadreDirecto(true));
		nClasesMasUnPadreDirecto_Inf.add(mOwlapi.getNumeroClasesMasDeUnPadreDirecto(true));
		Array sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass = new Array(ArrayType.ROW);
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass.add("Suma de padres directos de clases con mas de un padre directo");
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass.add("Ass.");
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass.add(mJena.getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(false));
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass.add(mOwlapi.getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(false));
		Array sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf = new Array(ArrayType.ROW);
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf.add("");
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf.add("Inf.");
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf.add(mJena.getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(true));
		sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf.add(mOwlapi.getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto(true));
		Array sumaRelacionesSubClassOf = new Array(ArrayType.ROW);
		sumaRelacionesSubClassOf.add("Suma de relaciones subClassOf");
		sumaRelacionesSubClassOf.add("Inf.");
		sumaRelacionesSubClassOf.add(mJena.getSumaRelacionesClase());
		sumaRelacionesSubClassOf.add(mOwlapi.getSumaRelacionesClase());
		Array sumaRelacionesSubClassOfThing = new Array (ArrayType.ROW);
		sumaRelacionesSubClassOfThing.add("Suma de relaciones subClassOf del nodo Thing");
		sumaRelacionesSubClassOfThing.add("Inf.");
		sumaRelacionesSubClassOfThing.add(mJena.getSumaRelacionesThing());
		sumaRelacionesSubClassOfThing.add(mOwlapi.getSumaRelacionesThing());
		Array sumaAttributos = new Array(ArrayType.ROW);
		sumaAttributos.add("Suma atributos");
		sumaAttributos.add("Inf.");
		sumaAttributos.add(mJena.getSumaAtributos());
		sumaAttributos.add(mOwlapi.getSumaAtributos());
		// Add the rows to the matrix
		matrixMetricasJerarquicas.add(titles2);
		matrixMetricasJerarquicas.add(nClasesHoja);
		matrixMetricasJerarquicas.add(sumaPadresDirectosHojas);
		matrixMetricasJerarquicas.add(sumaPadresDirectosClases_Ass);
		matrixMetricasJerarquicas.add(sumaPadresDirectosClases_Inf);
		matrixMetricasJerarquicas.add(nClasesMasUnPadreDirecto_Ass);
		matrixMetricasJerarquicas.add(nClasesMasUnPadreDirecto_Inf);
		matrixMetricasJerarquicas.add(sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass);
		matrixMetricasJerarquicas.add(sumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf);
		matrixMetricasJerarquicas.add(sumaRelacionesSubClassOf);
		matrixMetricasJerarquicas.add(sumaRelacionesSubClassOfThing);
		matrixMetricasJerarquicas.add(sumaAttributos);
	}
	
	private void createExcelSheet3 (Book book, OquareBasicMetrics_Jena mJena, OquareBasicMetrics_OwlApi mOwlapi) {
		Matrix matrixMetricasJerarquicasCaminos = new Matrix(book, "Métricas jerárquicas con caminos");
		Array titles3 = new Array(ArrayType.ROW);
		titles3.add("");
		titles3.add("Jena");
		titles3.add("OWL API");
		Array nCaminosTotales = new Array(ArrayType.ROW);
		nCaminosTotales.add("Nº caminos totales");
		nCaminosTotales.add("Inf.");
		nCaminosTotales.add(mJena.getNumeroCaminosTotales());
		nCaminosTotales.add(mOwlapi.getNumeroCaminosTotales());
		Array nSumaCaminosTotales = new Array(ArrayType.ROW);
		nSumaCaminosTotales.add("Suma de las longitudes de todos los caminos");
		nSumaCaminosTotales.add("Inf.");
		nSumaCaminosTotales.add(mJena.getSumaLongitudCaminosHojaHastaThing());
		nSumaCaminosTotales.add(mOwlapi.getSumaLongitudCaminosHojaHastaThing());
		Array profundidad_Ass = new Array(ArrayType.ROW);
		profundidad_Ass.add("Profunidad máxima");
		profundidad_Ass.add("Ass.");
		profundidad_Ass.add(mJena.getProfundidadMaxima(false));
		profundidad_Ass.add(mOwlapi.getProfundidadMaxima(false));
		Array profundidad_Inf = new Array(ArrayType.ROW);
		profundidad_Inf.add("");
		profundidad_Inf.add("Inf.");
		profundidad_Inf.add(mJena.getProfundidadMaxima(true));
		profundidad_Inf.add(mOwlapi.getProfundidadMaxima(true));
		Array ciclos_Ass = new Array(ArrayType.ROW);
		ciclos_Ass.add("Ciclos");
		ciclos_Ass.add("Ass.");
		ciclos_Ass.add(mJena.getNumberOfCycles(false));
		ciclos_Ass.add(mOwlapi.getNumberOfCycles(false));
		Array ciclos_Inf = new Array(ArrayType.ROW);
		ciclos_Inf.add("");
		ciclos_Inf.add("Inf.");
		ciclos_Inf.add(mJena.getNumberOfCycles(true));
		ciclos_Inf.add(mOwlapi.getNumberOfCycles(true));
		// Add the rows to the matrix
		matrixMetricasJerarquicasCaminos.add(titles3);
		matrixMetricasJerarquicasCaminos.add(nCaminosTotales);
		matrixMetricasJerarquicasCaminos.add(nSumaCaminosTotales);	
		matrixMetricasJerarquicasCaminos.add(profundidad_Ass);
		matrixMetricasJerarquicasCaminos.add(profundidad_Inf);
		matrixMetricasJerarquicasCaminos.add(ciclos_Ass);
		matrixMetricasJerarquicasCaminos.add(ciclos_Inf);
	}
	
	private void saveDetailedFiles_OwlApi (File outputDir, OquareBasicMetrics_OwlApi mOwlapi) throws IOException {
		File outputDirOwlApi = new File(outputDir.getAbsolutePath()+File.separator+"OwlApi");
		outputDirOwlApi.delete();
		outputDirOwlApi.mkdir();
		saveInfo(outputDirOwlApi, "NumeroClases.txt", mOwlapi.getNumeroClasesStr());
		saveInfo(outputDirOwlApi, "NumeroClasesHoja.txt", mOwlapi.getNumeroClasesHojaStr());
		saveInfo(outputDirOwlApi, "SumaPadresDirectosClasesHoja.txt", mOwlapi.getSumaPadresDirectosClasesHojaStr());
		saveInfo(outputDirOwlApi, "SumaPadresDirectosClases_(Asserted).txt", mOwlapi.getSumaPadresDirectosClasesStr(false));
		saveInfo(outputDirOwlApi, "SumaPadresDirectosClases_(Inferred).txt", mOwlapi.getSumaPadresDirectosClasesStr(true));
		saveInfo(outputDirOwlApi, "SumaLongitudCaminosHojaHastaThing.txt", mOwlapi.getSumaLongitudCaminosHojaHastaThingStr());
		saveInfo(outputDirOwlApi, "NumeroCaminosTotales.txt", mOwlapi.getNumeroCaminosTotalesStr());
		saveInfo(outputDirOwlApi, "NumeroClasesMasDeUnPadreDirecto_(Asserted).txt", mOwlapi.getNumeroClasesMasDeUnPadreDirectoStr(false));
		saveInfo(outputDirOwlApi, "NumeroClasesMasDeUnPadreDirecto_(Inferred).txt", mOwlapi.getNumeroClasesMasDeUnPadreDirectoStr(true));
		saveInfo(outputDirOwlApi, "NumeroTotalDeInstancias.txt", mOwlapi.getNumeroTotalDeInstanciasStr());
		saveInfo(outputDirOwlApi, "NumeroDeUsosPropiedades.txt", mOwlapi.getNumeroDeUsosPropiedadesStr());
		saveInfo(outputDirOwlApi, "SumaRelacionesClase.txt", mOwlapi.getSumaRelacionesClaseStr());
		saveInfo(outputDirOwlApi, "SumaRelacionesThing.txt", mOwlapi.getSumaRelacionesThingStr());
		saveInfo(outputDirOwlApi, "SumaAnotaciones.txt", mOwlapi.getSumaAnotacionesStr());
		saveInfo(outputDirOwlApi, "SumaAtributos.txt", mOwlapi.getSumaAtributosStr());
		saveInfo(outputDirOwlApi, "ProfundidadMaxima_(Asserted).txt", mOwlapi.getProfundidadMaximaStr(false));
		saveInfo(outputDirOwlApi, "ProfundidadMaxima_(Inferred).txt", mOwlapi.getProfundidadMaximaStr(true));
		saveInfo(outputDirOwlApi, "NumeroClasesDefinidas.txt", mOwlapi.getNumeroClasesDefinidasStr());
		saveInfo(outputDirOwlApi, "NumeroClasesDisjuntas.txt", mOwlapi.getNumeroClasesDisjuntasStr());
		saveInfo(outputDirOwlApi, "SumaPadresDirectosDeClasesConMasDeUnPadreDirecto_(Asserted).txt", mOwlapi.getSumaPadresDirectosDeClasesConMasDeUnPadreDirectoStr(false));
		saveInfo(outputDirOwlApi, "SumaPadresDirectosDeClasesConMasDeUnPadreDirecto_(Inferred).txt", mOwlapi.getSumaPadresDirectosDeClasesConMasDeUnPadreDirectoStr(true));
	}
	
	private void saveDetailedFiles_Jena (File outputDir, OquareBasicMetrics_Jena mJena) throws IOException {
		File outputDirJena = new File(outputDir.getAbsolutePath()+File.separator+"Jena");
		outputDirJena.delete();
		outputDirJena.mkdir();
		mJena.getJustification();
		//saveInfo(outputDirOwlApi, "NumeroClases.txt", mOwlapi.getNumeroClasesStr());
		//saveInfo(outputDirOwlApi, "NumeroClasesHoja.txt", mOwlapi.getNumeroClasesHojaStr());
		//saveInfo(outputDirOwlApi, "SumaPadresDirectosClasesHoja.txt", mOwlapi.getSumaPadresDirectosClasesHojaStr());
		//saveInfo(outputDirOwlApi, "SumaPadresDirectosClases_(Asserted).txt", mOwlapi.getSumaPadresDirectosClasesStr(false));
		saveInfo(outputDirJena, "SumaPadresDirectosClases_(Inferred).txt", mJena.getJustification().getSumaPadresDirectosClasesStr(mJena.getSumaPadresDirectosClases(true)));
		//saveInfo(outputDirOwlApi, "SumaLongitudCaminosHojaHastaThing.txt", mOwlapi.getSumaLongitudCaminosHojaHastaThingStr());
		//saveInfo(outputDirOwlApi, "NumeroCaminosTotales.txt", mOwlapi.getNumeroCaminosTotalesStr());
		//saveInfo(outputDirOwlApi, "NumeroClasesMasDeUnPadreDirecto_(Asserted).txt", mOwlapi.getNumeroClasesMasDeUnPadreDirectoStr(false));
		saveInfo(outputDirJena, "NumeroClasesMasDeUnPadreDirecto_(Inferred).txt", mJena.getJustification().getNumeroClasesMasDeUnPadreDirectoStr(mJena.getNumeroClasesMasDeUnPadreDirecto(true)));
		saveInfo(outputDirJena, "NumeroTotalDeInstancias.txt", mJena.getJustification().getNumeroTotalDeInstanciasStr(mJena.getNumeroTotalDeInstancias()));
		saveInfo(outputDirJena, "NumeroDeUsosPropiedades.txt", mJena.getJustification().getNumeroDeUsosPropiedadesStr(mJena.getNumeroDeUsosPropiedades()));
		saveInfo(outputDirJena, "SumaRelacionesClase.txt", mJena.getJustification().getSumaRelacionesClaseStr(mJena.getSumaRelacionesClase()));
		//saveInfo(outputDirOwlApi, "SumaRelacionesThing.txt", mOwlapi.getSumaRelacionesThingStr());
		//saveInfo(outputDirOwlApi, "SumaAnotaciones.txt", mOwlapi.getSumaAnotacionesStr());
		//saveInfo(outputDirOwlApi, "SumaAtributos.txt", mOwlapi.getSumaAtributosStr());
		//saveInfo(outputDirOwlApi, "ProfundidadMaxima_(Asserted).txt", mOwlapi.getProfundidadMaximaStr(false));
		//saveInfo(outputDirOwlApi, "ProfundidadMaxima_(Inferred).txt", mOwlapi.getProfundidadMaximaStr(true));
	}
	
}
