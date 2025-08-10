package PopupHandling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScriptPopup {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 
 driver.manage().window().maximize();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 driver.get("https://demowebshop.tricentis.com/");
 
 
 driver.findElement(By.xpath("//input[@type='submit']")).click();
 Thread.sleep(2000);
 Alert al  = driver.switchTo().alert();
 al.accept();
 
 
	}

}
