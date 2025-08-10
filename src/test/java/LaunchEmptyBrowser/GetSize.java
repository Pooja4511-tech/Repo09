package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;

public class GetSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
  driver.get("https://www.flipkart.com/");

  Dimension size = driver.manage().window().getSize();
  System.out.println("Height = " + size.getHeight());
  System.out.println("Width = " + size.getWidth());

  driver.close();
	}

}
