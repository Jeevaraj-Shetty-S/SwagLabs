package common;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReaderCheckOut 
{
	public static List<String[]> getLoginData(String filePath) throws Exception {
		List<String[]> data = new ArrayList<>();	
		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheetAt(0);
		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row != null && row.getCell(0) != null && row.getCell(1) != null) 
			{
				String firstname = row.getCell(0).toString();
				String lastname = row.getCell(1).toString();
				String zip = row.getCell(2).toString();
				data.add(new String[]{firstname, lastname,zip});
			}
		}
		workbook.close();
		return data;
	}
}