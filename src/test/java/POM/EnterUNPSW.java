package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterUNPSW {
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.get("https://www.instagram.com/");

InstaLoginPage lp = new InstaLoginPage(driver);
lp.getUntf().sendKeys("pooja");
lp.getPwtf().sendKeys("ps4511");
Thread.sleep(2000);

driver.navigate().refresh();

Thread.sleep(2000);

lp.getUntf().sendKeys("pooja");
lp.getPwtf().sendKeys("ps4511");


	}

}
