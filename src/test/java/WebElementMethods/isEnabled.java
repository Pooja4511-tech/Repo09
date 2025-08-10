package WebElementMethods;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//it is used to verify WebElement is enabled or not 
public class isEnabled {

	public static void main(String[] args) throws Throwable {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.instagram.com/");
	        Thread.sleep(2000);
	        WebElement user1= driver.findElement(By.xpath("//input[@name='username']")); //.sendKeys("Pooja");
            WebElement pass = driver.findElement(By.xpath("//input[@name='password']"));  //.sendKeys("387324980");
	        WebElement submit = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button"));
	        System.out.println(user1.isEnabled());
	        System.out.println(pass.isEnabled());
	        System.out.println(submit.isEnabled());
	        
	        
	}

}
