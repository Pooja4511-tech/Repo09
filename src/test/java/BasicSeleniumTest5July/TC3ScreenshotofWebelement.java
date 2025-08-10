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

public class TC3ScreenshotofWebelement {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
  // Testcase:3
   //1)Navigate to swiggy
	 //2)take screenshot of swiggy icon
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.swiggy.com/");
		
		WebElement login = driver.findElement(By.className("_1NDpI"));

		//TakesScreenshot loginSS = (TakesScreenshot)login;

		File temp3 = login.getScreenshotAs(OutputType.FILE);
		File perm3 = new File("./Screenshots/swiggy-logo.png");

		FileHandler.copy(temp3, perm3);

	}

}
