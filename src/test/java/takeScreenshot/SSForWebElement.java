package takeScreenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class SSForWebElement {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
driver.get("https://excalidraw.com/");
Thread.sleep(2000);

WebElement login = driver.findElement(By.xpath("//button[text()='Share']"));

//TakesScreenshot loginSS = (TakesScreenshot)login;

File temp2 = login.getScreenshotAs(OutputType.FILE);
File perm2 = new File("./Screenshots/loginButton.png");

FileHandler.copy(temp2, perm2);

	}

}
