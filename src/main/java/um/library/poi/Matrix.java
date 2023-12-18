package um.library.poi;

import java.util.LinkedList;

import org.apache.poi.xssf.usermodel.XSSFSheet;

public class Matrix extends LinkedList<Array> {

	private static final long serialVersionUID = -6938218717684142039L;
	private XSSFSheet worksheet = null;
	
	public Matrix (Book book, String worksheetName) {
		super();
		this.worksheet = book.getWorkbook().createSheet(worksheetName);
		book.getMatrixList().add(this);
	}
	
	@Override
	public boolean add(Array a) {		
		// Check that the number 
		boolean result = super.add(a);
		a.createDataInXSSFSheet(this.worksheet);
		return result;
	}

	// GETTERS AND SETTERS

	public XSSFSheet getXSSFSheet() {
		return worksheet;
	}
	
	public String getWorksheetName () {
		return this.worksheet.getSheetName();
	}
	
}
