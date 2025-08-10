package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
    //It is one of the relative paths
	//It  is multi directional
		//a) xpath by attribute
		//b) xpath by textfunction
		//c)xpath by multipleattributes
		//d)xpath by contains
		//e) xpath by starts-with
		//f)xpath by ends-with
		//xpath by Surroundings
		//xpath by axis
		//xpath by Indexing
		
		//always starts with //input[@value='Subscribe']
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//driver.findElement(By.id("small-searchterms")).sendKeys("Pooja");
		//driver.findElement(By.cssSelector("input[value='Search']")).click();
		driver.findElement(By.xpath("//input[@value='Subscribe']")).click();
		Thread.sleep(3000);
		//xpath by attribute
		driver.findElement(By.xpath("//label[@for='pollanswers-1']")).click();
		driver.findElement(By.xpath("//input[@value='Vote']")).click();
		//xpath by textfunction

		
	}

}
