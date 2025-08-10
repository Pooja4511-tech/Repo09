package LaunchEmptyBrowser;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //getWindowHandles
	//wht action, type of argument it is taking and return type
	//It is used to capture all window ID of the webpages that are opened by our selenium
	//returntype is Set<String>
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.name("q")).sendKeys("iphone");
		driver.findElement(By.className("_2iLD__")).click();
		driver.findElement(By.className("KzDlHZ")).click();
		
		
		Set<String> ids = driver.getWindowHandles();
		System.out.println(ids);
		//driver.quit();
		
		
		
		
	}

}
