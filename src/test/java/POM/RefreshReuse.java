package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RefreshReuse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 driver.get("https://www.instagram.com/");
 driver.findElement(By.name("username")).sendKeys("ps_4511");
 driver.findElement(By.name("password")).sendKeys("Mauli@4511");
 driver.navigate().refresh();
 
 driver.findElement(By.name("username")).sendKeys("ps_4511");
 driver.findElement(By.name("password")).sendKeys("Mauli@4511");
	}

}
