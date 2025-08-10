package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://demowebshop.tricentis.com/");
 List<WebElement> links =driver.findElements(By.tagName("a"));
 System.out.println(links.size());
 Thread.sleep(3000);
 driver.get("https://www.flipkart.com/");
 List<WebElement> link2 =driver.findElements(By.tagName("a"));
 System.out.println(link2.size());
 driver.get("https://www.myntra.com/");
 List<WebElement> link3 =driver.findElements(By.tagName("a"));
 System.out.println(link3.size());
 driver.get("https://www.amazon.in/");
 List<WebElement> link4 =driver.findElements(By.tagName("a"));
 System.out.println(link4.size());
 
	}

}