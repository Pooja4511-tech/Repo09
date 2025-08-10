package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clickAndHold {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
 Thread.sleep(1000);
 driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("Pooja");
 driver.findElement(By.xpath("//input[@id='password']")).sendKeys("password");
 
 Thread.sleep(1000);
 WebElement clickAndHold = driver.findElement(By.xpath("//div[contains(@class, 'shownhide')]"));
 Actions actions = new Actions(driver);
 actions.clickAndHold(clickAndHold).perform();
 
 Thread.sleep(1000);
 actions.release(clickAndHold).perform();
	}

}
