package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElementsAmazon {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.amazon.com/");
    Thread.sleep(2000);
    driver.findElement(By.xpath("//input[@id ='twotabsearchtextbox']")).sendKeys("SamSung");
    driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
    List<WebElement> AddTocart = driver.findElements(By.xpath("//button[@aria-label='Add to cart']"));
    for (WebElement select: AddTocart) {
 	   select.click();
 	   Thread.sleep(1000);
 	   
    }
    
	}

}
