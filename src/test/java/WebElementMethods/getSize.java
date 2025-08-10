package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class getSize {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.instagram.com/");
      Thread.sleep(2000);
      
     // WebElement buttnSize = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button"));
      Dimension buttnSize = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button")).getSize();
      //System.out.println(buttnSize.getSize());
      System.out.println(buttnSize);
      System.out.println(buttnSize.getHeight());
      System.out.println(buttnSize.getWidth());
      
      
	}

}
