package BasicSeleniumTest5July;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC6CaptureText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1)navigate to demowebshop
	 //2)click on login link
	 //3)capture "Welcome, Please Sign In!" text and print it
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		String welcomeMsg = driver.findElement(By.xpath("//h1[text()='Welcome, Please Sign In!']")).getText();
		System.out.println("Captured message: " + welcomeMsg);

		
	}

}
