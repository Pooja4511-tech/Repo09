package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByContains {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
Thread.sleep(3000);
WebElement subheading =  driver.findElement(By.xpath("//h2 [contains(text(), 'to our')]"));
System.out.println(subheading.getText());

driver.findElement(By.xpath("//a[contains(@class, 'ico-register')]")).click();

	}

}
