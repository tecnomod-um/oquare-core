package um.library.poi;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedList;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Book { 

	private XSSFWorkbook workbook = null;
	private LinkedList<Matrix> matrixList = null;

	public Book () {
		this.workbook = new XSSFWorkbook();
		this.matrixList = new LinkedList<Matrix>();
	}
	
	// OTHER METHODS
	
	public void saveAsExcelFile (File file) throws IOException {
		FileOutputStream stream = new FileOutputStream(file);
		this.workbook.write(stream);
		stream.close();
	}
	
	public File saveAsExcelFile () throws IOException {
		File tmpFile = File.createTempFile("excel", ".xlsx");
		tmpFile.delete();
		saveAsExcelFile(tmpFile);
		return tmpFile;
	}
	
	// GETTERS AND SETTERS
	
	public XSSFWorkbook getWorkbook() {
		return workbook;
	}
	
	public LinkedList<Matrix> getMatrixList() {
		return matrixList;
	}
	
}
