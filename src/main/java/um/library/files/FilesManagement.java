package um.library.files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;

import um.library.statistic.SimpleMetric;

public class FilesManagement {

	/**
	 * Write in the outpuFile the string array that is a parameter using as a
	 * separator the parameter separator
	 * 
	 * @param outputFile
	 *            File with the output
	 * @param stringArray
	 *            Array with the strings to be saved
	 * @param separator
	 *            Separator that will split the output file
	 * @param append
	 *            No borrar lo que ya hab�a en el fichero...
	 * @return File saved.
	 * 
	 * @throws IOException
	 *             Problems writing the file
	 */
	public static File writeStringArrayInAFile(File outputFile,
			String[] stringArray, char separator, boolean append)
			throws IOException {

		FileWriter fw = new FileWriter(outputFile.getAbsoluteFile(), append);
		BufferedWriter bw = new BufferedWriter(fw);
		for (String currentString : stringArray) {
			bw.write(currentString + separator);
		}
		bw.close();

		return outputFile;
	}
	
	public static File writeStringArrayInAFile(File outputFile,
			List<String> stringList, char separator, boolean append)
			throws IOException {

		FileWriter fw = new FileWriter(outputFile.getAbsoluteFile(), append);
		BufferedWriter bw = new BufferedWriter(fw);
		for (String currentString : stringList) {
			bw.write(currentString + separator);
		}
		bw.close();

		return outputFile;
	}


	/**
	 * Load the outpuFile and return its content as an string array split by the
	 * parameter separator
	 * 
	 * @param inputFile
	 *            Input file with the content
	 * @param separator
	 *            Separator to split the content of the file
	 * @return String array with the content of the file split by the input
	 *         parameter separator
	 * @throws IOException
	 *             Problems reading the file
	 */
	public static String[] loadStringArrayFromAFile(String inputFilePath,
			char separator) throws IOException {

		BufferedReader br = null;

		if (inputFilePath.toLowerCase().startsWith("http://")) {
			URL url = new URL(inputFilePath);
			URLConnection connection = url.openConnection();
			br = new BufferedReader(new InputStreamReader(
					connection.getInputStream()));
		} else {
			FileReader fr = new FileReader(inputFilePath);
			br = new BufferedReader(fr);
		}

		String fileContent = "";
		String sCadena = null;
		// reads to the end of the stream
		while ((sCadena = br.readLine()) != null) {
			fileContent = fileContent + sCadena + '\n';
		}

		br.close();

		return fileContent.split(String.valueOf(separator));

	}

	/**
	 * Check if a path of a file (local or URL) exits
	 * 
	 * @param pathFileOrURL
	 *            Path to check the existence
	 * @return True if the file exists and false if it is inaccessible
	 * 
	 */
	public static boolean checkFileExistence_LocalORUrl(String pathFileOrURL) {

		if (pathFileOrURL.toLowerCase().startsWith("http:")) {

			try {
				HttpURLConnection.setFollowRedirects(false);
				// note : you may also need
				// HttpURLConnection.setInstanceFollowRedirects(false)
				HttpURLConnection con = (HttpURLConnection) new URL(
						pathFileOrURL).openConnection();
				con.setRequestMethod("HEAD");
				return (con.getResponseCode() == HttpURLConnection.HTTP_OK);
			} catch (Exception e) {
				e.printStackTrace();
				return false;
			}

		} else {
			return (new File(pathFileOrURL)).exists();
		}

	}

	public static String removeSpecialCharactersFromFileName(String fileName) {
		return fileName.replaceAll("[^a-zA-Z0-9\\._]+", "_");
	}

	// Define different functions that save into a file different objects

	public static File saveCSVFile(File dstFile,
			HashMap<String, List<SimpleMetric<?>>> mapListMetrics,
			String keyName) throws IOException {

		// Define the separator...
		char separator = ';';
		char charRemplazo = '_';

		// Creamos un fichero si es nulo...
		if (dstFile == null) {
			dstFile = File.createTempFile("csvFile", ".csv");
		}

		// Create the file where we will save it...
		FileWriter fw = new FileWriter(dstFile);
		BufferedWriter bw = new BufferedWriter(fw);
		// Guardamos la informaci�n...
		boolean flag = true;
		for (String currentPattern : mapListMetrics.keySet()) {
			List<SimpleMetric<?>> currentListMetrics = mapListMetrics
					.get(currentPattern);
			String currentLine = currentPattern + separator;
			String currenHeader = keyName + separator;
			for (SimpleMetric<?> metrics : currentListMetrics) {
				String value = null;
				if (flag) {
					value = metrics.getName();
					value = value.replace(separator, charRemplazo);
					currenHeader = currenHeader + value + separator;
				}
				value = metrics.getValue().toString();
				value = value.replace(separator, charRemplazo);
				currentLine = currentLine + value + separator;
			}
			// Write the header...
			if (flag) {
				flag = false;
				if (currenHeader.endsWith(String.valueOf(separator))) {
					currenHeader = currenHeader.substring(0,
							currenHeader.length() - 1)
							+ "\n";
				}
				bw.write(currenHeader);
			}
			// Write the line...
			if (currentLine.endsWith(String.valueOf(separator))) {
				currentLine = currentLine
						.substring(0, currentLine.length() - 1) + "\n";
			}
			bw.write(currentLine);
		}
		bw.close();

		return dstFile;

	}

	public static File saveCSVFile(File dstFile,
			List<List<SimpleMetric<?>>> listListMetrics) throws IOException {

		String[] rows = new String[listListMetrics.size() + 1];
		String header = null;
		int countRows = 1;
		for (List<SimpleMetric<?>> currentMetricRow : listListMetrics) {
			String currentRow = "";
			String currentHeader = "";
			for (SimpleMetric<?> currentSimpleMetric : currentMetricRow) {
				if (header == null) {
					currentHeader = currentHeader
							+ currentSimpleMetric.getName().toString();
					currentHeader = currentHeader + ";";
				}
				currentRow = currentRow
						+ currentSimpleMetric.getValue().toString();
				currentRow = currentRow + ";";
			}
			if (currentHeader.endsWith(";")) {
				currentHeader = currentHeader.subSequence(0,
						currentHeader.length() - 1).toString();
			}
			rows[0] = currentHeader;
			header = currentHeader;
			if (currentRow.endsWith(";")) {
				currentRow = currentRow.subSequence(0,
						(currentRow.length() - 1)).toString();
			}
			rows[countRows] = currentRow;
			countRows++;
		}

		// Guardamos el fichero...
		FilesManagement.writeStringArrayInAFile(dstFile, rows, '\n', false);

		return dstFile;

	}

	public static List<List<SimpleMetric<?>>> loadCSVFile(File srcFile)
			throws IOException {

		// Define the separator...
		char separator = ';';

		// Create the file where we will save it...
		FileReader rw = new FileReader(srcFile);
		BufferedReader br = new BufferedReader(rw);
		// Cargamos el header...
		String[] headerNames = br.readLine().split(String.valueOf(separator));
		// Cargamos el resto del fichero...
		String sCurrentLine;
		List<List<SimpleMetric<?>>> result = new LinkedList<List<SimpleMetric<?>>>();
		while ((sCurrentLine = br.readLine()) != null) {
			String[] rowValues = sCurrentLine.split(String.valueOf(separator));
			List<SimpleMetric<?>> currentSimpleMetrics = new LinkedList<SimpleMetric<?>>();
			for (int i = 0; i < rowValues.length; i++) {
				SimpleMetric<String> simpleMetric = new SimpleMetric<String>(
						headerNames[i], rowValues[i]);
				currentSimpleMetrics.add(simpleMetric);
			}
			result.add(currentSimpleMetrics);
		}

		return result;

	}

	public static HashMap<String, List<SimpleMetric<?>>> loadCSVFile(
			File srcFile, String keyColumn) throws IOException {

		// Define the result variable...
		HashMap<String, List<SimpleMetric<?>>> result = new HashMap<String, List<SimpleMetric<?>>>();

		// Load the file...
		List<List<SimpleMetric<?>>> obj = loadCSVFile(srcFile);

		// We extract the index of the keyColumn (if this exists)
		int indexKeyColumn = 0;
		for (SimpleMetric<?> currentMetric : obj.get(0)) {
			if (currentMetric.getName().compareTo(keyColumn) == 0)
				break;
			indexKeyColumn++;
		}
		if (indexKeyColumn == obj.get(0).size())
			throw new IllegalArgumentException("The key Columna (" + keyColumn
					+ ") was not found");

		// We extract the key Column...
		for (List<SimpleMetric<?>> objList : obj) {
			SimpleMetric<?> keyMetric = objList.get(indexKeyColumn);
			objList.remove(indexKeyColumn);
			result.put(keyMetric.getValue().toString(), objList);
		}

		return result;

	}

	public static HashMap<String, List<SimpleMetric<?>>> mergeCSVFiles(
			List<File> srcFiles, List<String> idFiles, String keyColumn)
			throws IOException {

		// Precondition...
		if ((idFiles != null) && (srcFiles.size() != idFiles.size())) {
			throw new IllegalArgumentException(
					"The number of files and their identifiers must be equal.");
		}

		// Cargamos todos los ficheros y luego los juntamos...
		List<HashMap<String, List<SimpleMetric<?>>>> resultTmp = new LinkedList<HashMap<String, List<SimpleMetric<?>>>>();
		for (File currentSrcFile : srcFiles) {
			resultTmp.add(loadCSVFile(currentSrcFile, keyColumn));
		}

		// Precondition... Verify that all the CSV have the same number of
		// elements...
		Set<String> keySet = null;
		Integer numElement = null;
		for (HashMap<String, List<SimpleMetric<?>>> currentObj : resultTmp) {
			if (numElement == null) {
				numElement = currentObj.size();
				keySet = currentObj.keySet();
			}
			if (numElement != currentObj.size())
				throw new IllegalArgumentException(
						"The number of elements of the CSV to join must be the same");
		}

		// Result...
		HashMap<String, List<SimpleMetric<?>>> result = new HashMap<String, List<SimpleMetric<?>>>();
		for (String currentKey : keySet) {
			LinkedList<SimpleMetric<?>> currentSetMetrics = new LinkedList<SimpleMetric<?>>();
			int count = 0;
			for (HashMap<String, List<SimpleMetric<?>>> currentObj : resultTmp) {
				// Add the prefix to the header...
				List<SimpleMetric<?>> currentObjList = currentObj
						.get(currentKey);
				if (idFiles != null) {
					LinkedList<SimpleMetric<?>> newCurrentObjList = new LinkedList<SimpleMetric<?>>();
					for (SimpleMetric<?> currentSimpleMetric : currentObjList) {
						SimpleMetric<?> newSimpleMetric = new SimpleMetric<Object>(
								idFiles.get(count) + "_"
										+ currentSimpleMetric.getName(),
								currentSimpleMetric.getValue());
						newCurrentObjList.add(newSimpleMetric);
					}
					currentObjList = newCurrentObjList;
				}
				currentSetMetrics.addAll(currentObjList);
				count++;
			}
			result.put(currentKey, currentSetMetrics);
		}

		return result;
	}

	public static BufferedReader loadFile(String path) {
		BufferedReader br = null;

		try {

			br = new BufferedReader(new FileReader(path));

			return br;

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (br != null)
					br.close();
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		return null;

	}

	public static File url2File(String urlTxt) throws IOException {
		URL url = new URL(urlTxt);
		File destination = File.createTempFile("tmp", "xml");
		FileUtils.copyURLToFile(url, destination);
		return destination;
	}

	public static File url2File(String prefix, String urlTxt)
			throws IOException {
		URL url = new URL(urlTxt);
		File destination = File.createTempFile(prefix, "xml");
		FileUtils.copyURLToFile(url, destination);
		return destination;
	}

	public static File url2File(String urlTxt, File destination)
			throws IOException {
		URL url = new URL(urlTxt);
		FileUtils.copyURLToFile(url, destination);
		return destination;
	}
	
	public static File url2File(String urlTxt, File destination, int connectionTimeout, int readTimeout) throws IOException {
		URL url = new URL(urlTxt);
		FileUtils.copyURLToFile(url, destination, connectionTimeout, readTimeout);
		return destination;
	}

	public static Boolean isAFile(String str) {
		return !isAURL(str);
	}

	public static Boolean isAURL(String str) {
		return ((str.startsWith("http")) || (str.startsWith("ftp")));
	}

	public static File inputStream2TmpFile(InputStream is) {
		try {
			// STEP 1: create the tmp file
			File tmpFile = File.createTempFile("tmp", "");
			
			// STEP 2: copy the input stream
			byte[] buffer = new byte[is.available()];
			is.read(buffer);
			
			OutputStream os = new FileOutputStream(tmpFile);
			os.write(buffer);
			
			// STEP 3: return the tmp file
			return tmpFile;
			
		} catch (IOException ex) {
			throw new IllegalStateException(ex.getMessage());
		}

	}

}
