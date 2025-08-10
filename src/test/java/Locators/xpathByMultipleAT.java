package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByMultipleAT {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);

	
	
		//xpath by multiple attributes

		driver.findElement(By.xpath("//label[@for='pollanswers-4' and text()='Very bad']")).click();
		driver.findElement(By.xpath("//input[@value='Vote']")).click();
	}

}
