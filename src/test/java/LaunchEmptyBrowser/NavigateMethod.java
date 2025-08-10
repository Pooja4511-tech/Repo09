package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethod {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
   WebDriver driver = new ChromeDriver();
   driver.manage().window().maximize();
   driver.navigate().to("https://www.facebook.com/");
   Thread.sleep(2000);
   driver.navigate().to("https://www.instagram.com/");
   Thread.sleep(1000);
   driver.navigate().back();
   Thread.sleep(1000);
   driver.navigate().forward();
   Thread.sleep(1000);
   driver.navigate().refresh();
   
   
	}

}
