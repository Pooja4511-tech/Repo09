package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByTextfunction {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);

	
	
		//xpath by attribute

		driver.findElement(By.xpath("//a[text()='Become a Seller']")).click();
		
	}

}
