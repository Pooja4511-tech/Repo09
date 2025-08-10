package BasicSeleniumTest5July;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC2ScreenshotExplicitWait {
  public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		/* 1)Navigate to demowebshop
	 2)click on jewelery
	 3)click on add to product(2)
	 4)take screenshot of the toast message by using explicit wait */
		
		WebDriver driver = new ChromeDriver();		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Jewelry")).click();
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bar-notification")));
		File temp2 = login.getScreenshotAs(OutputType.FILE);
		File perm2 = new File("./Screenshots/toast.png");

		FileHandler.copy(temp2, perm2);
	}

}
