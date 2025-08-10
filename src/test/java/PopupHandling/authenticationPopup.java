package PopupHandling;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class authenticationPopup {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//un, pw, sign in amd cancel
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 // Format: https://username:password@URL
        String url = "https://admin:admin@the-internet.herokuapp.com/basic_auth";

        driver.get(url);

        // Optional: Add assertion or print statement to confirm login
        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
		

	}

}
