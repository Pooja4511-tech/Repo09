package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstaDataExcel {

	public static void main(String[] args) throws Throwable, EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

		
		//step1
		FileInputStream fis = new FileInputStream("C:\\Users\\lenovo\\Desktop\\Playwright\\InstaData.xlsx");
		//step 2
		Workbook wb = WorkbookFactory.create(fis);
		
	    //step3
				Sheet sh = wb.getSheet("Sheet1");
		//step4 
				Row rw = sh.getRow(1);
				
		//Step5		
		
				String URL = rw.getCell(0).getStringCellValue();
				String UN = rw.getCell(1).getStringCellValue();
				String PWSD = rw.getCell(2).getStringCellValue();

				
				System.out.println(URL);
				System.out.println(UN);
				System.out.println(PWSD);
				
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

				driver.get(URL);
				Thread.sleep(2000);
				driver.findElement(By.name("username")).sendKeys(UN);
				driver.findElement(By.name("password")).sendKeys(PWSD);
	
	}
}
