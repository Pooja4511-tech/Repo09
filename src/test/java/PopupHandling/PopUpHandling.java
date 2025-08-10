package PopupHandling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PopUpHandling {
 //promptbutton
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoqa.com/alerts");
		WebElement promptBttn =driver.findElement(By.id("promtButton"));
		
		
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500).perform();
		Thread.sleep(1000);
		promptBttn.click();
		
		Alert ale = driver.switchTo().alert();
		Thread.sleep(1000);
		ale.sendKeys("Hari");
		Thread.sleep(1000);
		ale.accept();
		//ale.dismiss();
		
		
		
		
		
		
		
    //
	}

}
