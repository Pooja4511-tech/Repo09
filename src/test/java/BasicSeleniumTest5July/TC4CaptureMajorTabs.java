package BasicSeleniumTest5July;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC4CaptureMajorTabs {

	public static void main(String[] args)throws Throwable {

	//	 1)navigate to woodenStreet
	// 2)capture all the major tabs[sofas,living]
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.woodenstreet.com/");
		Thread.sleep(2000);
		
		List<WebElement> majorTabs = driver.findElements(By.xpath("//div[@class='style_headermenuContent__Rk11W header']//a"));
			    for (WebElement tab : majorTabs) {
		        String text = tab.getText().trim();
		        if (!text.isEmpty()) {
		            System.out.println(text);
		        }
		    }
		}		
	}
	


