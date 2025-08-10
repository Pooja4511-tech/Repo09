package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FullSceen {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.flipkart.com/");

 driver.manage().window().fullscreen();
 Thread.sleep(3000);
 driver.close();

 
	}

}
