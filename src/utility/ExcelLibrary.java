package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelLibrary implements AutoConstant {
	public static String getStringValueFromCell(String sheet, int row, int cell) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		String cellValue = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return cellValue;
	}

	public static boolean getbooleanValueFromCell(String sheet, int row, int cell) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		boolean cellValue = wb.getSheet(sheet).getRow(row).getCell(cell).getBooleanCellValue();
		return cellValue;
	}

	public static Date getDateValueFromCell(String sheet, int row, int cell) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		Date cellValue = wb.getSheet(sheet).getRow(row).getCell(cell).getDateCellValue();
		return cellValue;
	}

	public static double getNumericValueFromCell(String sheet, int row, int cell) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		double cellValue = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
		return cellValue;
	}

	public static int rowCount(String sheet) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		int rowCount = wb.getSheet(sheet).getLastRowNum();
		return rowCount;
	}

	public static void cellCount(String sheet) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		Workbook wb = new XSSFWorkbook(fis);
		for (int i = 0; i <= wb.getSheet(sheet).getLastRowNum(); i++) {
			short cellCount = wb.getSheet(sheet).getRow(i).getLastCellNum();
			System.out.println("number of cells present in " + i + "row " + "is :" + cellCount);
		}
	}
}
