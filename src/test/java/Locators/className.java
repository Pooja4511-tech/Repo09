package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class className  {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://demowebshop.tricentis.com/");
 //driver.findElement(By.className("ico-login")).click();
Thread.sleep(3000);
 System.out.println("Clicked");
 driver.findElement(By.id("small-searchterms")).sendKeys("Pooja");
 driver.findElement(By.className("button-1 search-box-button")).click();
 //it is used to identify web element by using attribute value called class 
 //this is least recommended
 //if the class name is compound is will give invalid selector exception
 
	}

}
