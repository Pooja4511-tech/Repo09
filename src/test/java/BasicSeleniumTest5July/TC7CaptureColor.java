package BasicSeleniumTest5July;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC7CaptureColor {
	public static void main(String[] args)throws Throwable {	
// 1)Navigate "https://www.actitime.com/"
// 2)locate "Try actiTIME for Free" button
//3)capture the color of button and print
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	driver.get("https://www.actitime.com/");
	Thread.sleep(2000);
	
	WebElement button = driver.findElement(By.linkText("Try actiTIME for Free"));
	String color = button.getCssValue("background-color");
	System.out.println("Button color is: " + color);

	
	}

}
