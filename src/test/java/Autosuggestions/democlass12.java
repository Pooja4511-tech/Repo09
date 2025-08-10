package Autosuggestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class democlass12 {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		
		//Step 5: Switch to new tab and extract info
		for (String windowHandle : driver.getWindowHandles()) {
		    driver.switchTo().window(windowHandle);
		}
		    
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Logout")).click();
		
	

	}
}
