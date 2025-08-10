package LaunchEmptyBrowser;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
     //
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Facebook")).click();
		driver.findElement(By.linkText("Twitter")).click();
		String id = driver.getWindowHandle();
		System.out.println(id);
		
		//all ids
		Set<String> allIds = driver.getWindowHandles();
		
		System.out.println(allIds);
		allIds.remove(id); //removing parent id
		System.out.println(allIds);
		//for each
		//Switching the driver control and close the child window
		for (String wid: allIds) {
			driver.switchTo().window(wid);
		        Thread.sleep(2000);
		        driver.close();
		}
	}

}
