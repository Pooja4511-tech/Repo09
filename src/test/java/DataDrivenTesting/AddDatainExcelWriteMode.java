package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class AddDatainExcelWriteMode {

	public static void main(String[] args) throws Throwable, IOException {
		// TODO Auto-generated method stub
  //step1 path
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\Playwright\\InstaData.xlsx");
			
		
  //step2 open excel
		Workbook wb =WorkbookFactory.create(fis);
		
  //step3 sheet
		Sheet sh = wb.getSheet("Sheet1");
		
  //step4 Row control
		Row rw = sh.getRow(1);
		
  //step5 call 
Cell cl = rw.createCell(3);

  //setp6 cell value setCell value
cl.setCellValue(false);
  //setp7 workbook write mode
FileOutputStream fos = new FileOutputStream("C:\\Users\\lenovo\\Desktop\\Playwright\\InstaData.xlsx");
 //step8
wb.write(fos);

wb.close();
  
	}

}
