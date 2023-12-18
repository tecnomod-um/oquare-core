package um.library.poi;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;

import um.library.poi.Array.ArrayType;

public class Cell {

	public static XSSFCell createCell(XSSFRow row, int index, Object cellValue) {
		XSSFCell cell = row.createCell(index);
		addCellByType(cell, cellValue);
		return cell;
	}

	public static XSSFCell createCell(ArrayType type, XSSFRow row, Object cellValue) {
		if ( type == ArrayType.COLUMN ) {
			// Because getRowNum returns 0 if it is empty or there is one value
			if (row.cellIterator().hasNext()) {
				return createCell(row, row.getLastCellNum(), cellValue);
			} else {
				return createCell(row, 0, cellValue);
			}
		}
		else if ( type == ArrayType.ROW ) {
			// Because getRowNum returns 0 if it is empty or there is one value
			if (row.cellIterator().hasNext()) {
				return createCell(row, row.getLastCellNum(), cellValue);
			} else {
				return createCell(row, 0, cellValue);
			}
		}
		else {
			throw new IllegalStateException("The ");
		}
	}

	public static void addCellByType(XSSFCell cell, Object cellValue) {
		if (cellValue instanceof Boolean) {
			cell.setCellValue((Boolean) cellValue);
		} else if ((cellValue instanceof Integer)
				|| (cellValue instanceof Double)) {
			cell.setCellValue(Double.parseDouble(cellValue.toString()));
			
		} else {
			cell.setCellValue(cellValue.toString());
		}
	}

}
