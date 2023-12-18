package um.library.poi;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class ArrayTitled extends Array {

	private static final long serialVersionUID = -3674769682343693797L;
	private String title = null;
	
	public ArrayTitled (String title) {
		this(ArrayType.COLUMN, title);
	}
	
	public ArrayTitled (ArrayType type, String title ) {
		super(type);
		this.title = title;
	}
	
	// CREATE EXCEL FILE
	
	public void createDataInXSSFSheet (XSSFSheet sheet) {
		if ( super.getType() == ArrayType.COLUMN ) {
			// Create title as the fist row
			XSSFRow row = sheet.getRow(0);
			if ( row == null ) {
				row = sheet.createRow(0);
			}
			Cell.createCell(getType(), row, this.title);
			// Create the rest of data
			super.asXSSFColumn(sheet, 1);
		}
		else if ( super.getType() == ArrayType.ROW ) {
			XSSFRow row = sheet.getRow(0);
			if ( row == null ) {
				row = sheet.createRow(0);
			}
			else {
				row = sheet.createRow(sheet.getLastRowNum()+1);
			}
			Cell.createCell(getType(), row, this.title); 
			super.asXSSFRow(sheet, row);
		}
	}
	
	// GETTERS AND SETTERS
	
	public String getTitle() {
		return title;
	}
	
}
