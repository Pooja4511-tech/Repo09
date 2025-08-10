package handlingSynchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.instagram.com");
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	WebElement svgIcon = driver.findElement(By.xpath("//*[name()='svg' and @aria-label='Log in to Facebook']"));
	svgIcon.click();
 
 
	}

}
