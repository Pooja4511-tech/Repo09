package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
    //It is used to locate the web element using syntax
		// (By.cssSelector("tagname[attributeName = "AttributeValue"]"))
		//always write attribute value in single quotes
		//it is faster as it is unidirectional ..forward only not able to comeback
		//tag name must have atleast 1 AN-Av pair 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("small-searchterms")).sendKeys("Pooja");
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		
	}
}
