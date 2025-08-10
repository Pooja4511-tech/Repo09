package takeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeSSLoginPageinsta {

	public static void main(String[] args) throws IOException, Throwable {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
driver.get("https://www.instagram.com/accounts/login/");
Thread.sleep(2000);

//1. typecasting

TakesScreenshot ss1 = (TakesScreenshot)driver;

//strore in temp file
File temp1 = ss1.getScreenshotAs(OutputType.FILE);

//perm
File perm1 = new File("./Screenshots/instaLogin.png");
//copy temp to perm

FileHandler.copy(temp1, perm1);

	}

}
