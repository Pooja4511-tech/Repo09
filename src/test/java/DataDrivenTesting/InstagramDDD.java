package DataDrivenTesting;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstagramDDD {

	public static void main(String[] args) throws Throwable{
	
		// TODO Auto-generated method stub
		
		//step1
FileInputStream fis =new FileInputStream("C:\\Users\\lenovo\\Desktop\\Core_Java2025\\InstaCommonData.txt");
    
//step2
Properties prop = new Properties();

//step3
prop.load(fis);

//step4

String BROWSER = prop.getProperty("browser");
String URL = prop.getProperty("url");
String UN = prop.getProperty("un");
String PWSD = prop.getProperty("pswd");

System.out.println(BROWSER);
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
