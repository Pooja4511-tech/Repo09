package LaunchEmptyBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  //it is used to capture the window ID/Session ID of a webpage where the driver control is present.
  //(Parent Window)Return type is string 
		WebDriver driver = new ChromeDriver();
		driver.manage().window();
		driver.get("https://www.facebook.com/");
		String id = driver.getWindowHandle();
		System.out.println(id);
		
		
	}

}
