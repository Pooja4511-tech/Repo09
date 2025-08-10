package Autosuggestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqa {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://demoqa.com/text-box");
  Thread.sleep(2000);
  WebElement userName = driver.findElement(By.id("userName")); 
  userName.sendKeys("Pooja");
  System.out.println(userName.getText());
  System.out.println(userName.getAttribute("class"));
  System.out.println(userName.getCssValue("color"));
  WebElement uEmail = driver.findElement(By.id("userEmail"));
  uEmail.sendKeys("poojashind425@gmail.com");
  System.out.println(uEmail.getText());
  System.out.println(uEmail.getAttribute("class"));
  System.out.println(uEmail.getCssValue("color"));
  
  WebElement currentAddress= driver.findElement(By.id("currentAddress"));
  currentAddress.sendKeys("A700, Ravet. Pune");
  
  WebElement PAddress= driver.findElement(By.id("permanentAddress"));
  PAddress.sendKeys("Dindori, Nashik");
  
  
 driver.findElement(By.id("submit")).click();
 
	}

}
