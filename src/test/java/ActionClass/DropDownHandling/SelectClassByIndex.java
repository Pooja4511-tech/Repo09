package DropDownHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassByIndex {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
   WebDriver driver = new ChromeDriver();
   driver.manage().window().maximize();
   driver.get("https://demowebshop.tricentis.com/books");
   driver.findElement(By.partialLinkText("Books")).click();
   Thread.sleep(2000);
   //selectByVisibleText
   WebElement drop = driver.findElement(By.id("products-orderby"));
   Select sel = new Select(drop);
   sel.selectByVisibleText("Price: Low to High");
   // sel.deselectByVisibleText("Price: Low to High");
   Thread.sleep(2000);
   
   //selectByIndex
   WebElement display = driver.findElement(By.id("products-pagesize"));
   Select sel2 = new Select(display);
   
   sel2.selectByIndex(2);
   
   
   
   
   
   
	}

}
