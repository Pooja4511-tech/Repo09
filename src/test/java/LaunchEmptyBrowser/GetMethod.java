package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GetMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   WebDriver driver = new EdgeDriver();
   driver.get("https://www.flipkart.com/");
	}

}
