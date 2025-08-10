package ScrollBarHandling;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSExecutorwindowScrollBy {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
    
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://doodles.google/");

		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0, 1000)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0, 2000)");
		Thread.sleep(1000);
		
		
	}

}
