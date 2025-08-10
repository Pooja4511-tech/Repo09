package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByAxes {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://demowebshop.tricentis.com/");
 Thread.sleep(3000);
 driver.findElement(By.xpath("//input[@id='small-searchterms']/following-sibling::input")).click();
 
 
	}

}
