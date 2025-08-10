package BasicSeleniumTest5July;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC5copyPasteUsingActionClass {

	public static void main(String[] args)throws Throwable {
		// 1)Navigate to instagram
	 //2)enter Username
	 //3)copy Usernameandpaste in passwordtextfield [using Action class
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com/");
		WebElement username = driver.findElement(By.name("username"));
		WebElement password = driver.findElement(By.name("password"));

		username.sendKeys("pooja");
		Thread.sleep(2000);

		Actions actions = new Actions(driver);
		actions.doubleClick(username)
		       .keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL)
		       .click(password)
		       .keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL)
		       .build().perform();

	}

}
