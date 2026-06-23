package gericUtilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String readDataFromExcelSheet(String Sheetname, int row, int celNo) throws IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\nanip\\Desktop\\Core Java\\Automation_Switch2\\src\\test\\resources\\testdata\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String value = wb.getSheet(Sheetname).getRow(row).getCell(celNo).toString();
		wb.close();
		return value;

	}
	

}
