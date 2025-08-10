package Autosuggestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class lenskartAutoSuggestion {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.lenskart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@data-cy='searchInputField']")).sendKeys("lense");
		List<WebElement> lensematch = driver.findElements(By.xpath("//ul[@class='UL--wdbnwf czYuDv']/li"));
		for(WebElement lense : lensematch) {
			String text = lense.getText().trim();
			System.out.println(text);
		}
		
	}

}
