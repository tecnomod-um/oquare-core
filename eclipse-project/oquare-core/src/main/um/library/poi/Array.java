package um.library.poi;

import java.util.LinkedList;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class Array extends LinkedList<Object> {

	private static final long serialVersionUID = -8769506197148137205L;
	
	public enum ArrayType { ROW, COLUMN }
	private ArrayType type = null;
	
	public Array () {
		this(ArrayType.COLUMN);
	}
 	
	public Array (ArrayType type) {
		super();
		this.type = type;
	}
	
	// CREATE EXCEL FILE
	
	public void createDataInXSSFSheet (XSSFSheet sheet) {
		if ( this.type == ArrayType.COLUMN ) {
			asXSSFColumn(sheet, 0);
		}
		if ( this.type == ArrayType.ROW ) {
			asXSSFRow(sheet);
		}
	}
	
	// AUXILIARY METHODS
	
	protected void asXSSFColumn (XSSFSheet sheet, int rowStartIndex) {
		for ( Object currentCellObject : this ) {
			XSSFRow row = sheet.getRow(rowStartIndex);
			if ( row == null ) {
				row = sheet.createRow(rowStartIndex);
			}
			Cell.createCell(getType(), row, currentCellObject);
			rowStartIndex++;
		}
	}

	protected XSSFRow asXSSFRow (XSSFSheet sheet, XSSFRow row) {
		for ( Object currentCellValue : this ) {
			Cell.createCell(getType(), row, currentCellValue);
		}
		return row;
	}
	
	protected XSSFRow asXSSFRow (XSSFSheet sheet) {
		XSSFRow row = sheet.getRow(sheet.getLastRowNum());
		if (row==null) {
			row = sheet.createRow(sheet.getLastRowNum());
		}
		else if (row!=null) {
			row = sheet.createRow(sheet.getLastRowNum()+1); 
		}
		return asXSSFRow(sheet, row);
		
	}
	
	// GETTERS AND SETTERS
	
	public ArrayType getType() {
		return type;
	}
	
	public void setType(ArrayType type) {
		this.type = type;
	}
	
}
