package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getText {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://demowebshop.tricentis.com/books");
 Thread.sleep(2000);
 
 driver.findElement(By.xpath("//input[@class ='search-box-text ui-autocomplete-input']")).sendKeys("Fiction");
 driver.findElement(By.xpath("//input[@type ='submit']")).click();
 driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
 WebElement text = driver.findElement(By.xpath("//p[contains(text(), 'The product has been added to your')]"));
 System.out.println(text.getText());
 
 
	}

}
