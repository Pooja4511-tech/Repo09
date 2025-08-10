package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathBysurroundings {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
   WebDriver driver =new ChromeDriver();
   driver.manage().window().maximize();
   driver.get("https://www.zeptonow.com/");
   Thread.sleep(3000);
   driver.findElement(By.xpath("//h5[contains(text(), 'Vietnamese Cold')]/../../..//span[contains(text(), 'Add')]")).click();
   
   
	}

}
