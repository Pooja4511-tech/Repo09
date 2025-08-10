package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;

public class SetSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.facebook.com/");
 int width = 1000;
 int height =700;
 driver.manage().window().setSize(new Dimension(width, height));
 
	}

}
