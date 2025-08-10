package WebElementMethods;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed {

	public static void main(String[] args) throws Throwable {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.instagram.com/");
	        Thread.sleep(2000);
	        WebElement user1= driver.findElement(By.xpath("//input[@name='username']")); //.sendKeys("Pooja");
            WebElement pass = driver.findElement(By.xpath("//input[@name='password']"));  //.sendKeys("387324980");
	        WebElement submit = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button"));
	        System.out.println(user1.isDisplayed());
	        System.out.println(pass.isDisplayed());
	        System.out.println(submit.isDisplayed());
	        
	        
	        

	}

}
