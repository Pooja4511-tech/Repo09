package handlingSynchronization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webDriverWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  //explicit wait
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		
	}

}
