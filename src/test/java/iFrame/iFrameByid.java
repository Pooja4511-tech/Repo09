package iFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrameByid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        driver.get("https://www.selenium.dev/selenium/web/iframes.html ");
        //driver.switchTo().frame("iframe1");
        //driver.findElement(By.id("email")).sendKeys("Akash");
        
        //driver.switchTo().frame(0);
        //driver.findElement(By.id("email")).sendKeys("Akash");
	  
        WebElement id = driver.findElement(By.id("iframe1"));
        driver.switchTo().frame(id);
        driver.findElement(By.id("email")).sendKeys("Akash");
        
	
	}

}
