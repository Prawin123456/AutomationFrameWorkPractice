package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
	
public String toReadDataFromExcel(String sheetname,int row,int cell) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis =new FileInputStream("C:\\Users\\DELL\\git\\repository2\\opencartDemoFramework\\src\\test\\resources\\AutomationPractice.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String work = wb.getSheet(sheetname).getRow(row).getCell(cell).toString();
		return work;
		
		
	}	
	
	
}
