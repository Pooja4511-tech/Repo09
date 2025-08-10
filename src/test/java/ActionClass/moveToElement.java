package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class moveToElement {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/"); // sample test page
        Thread.sleep(2000);
      

        // 1. Mouse Hover
        WebElement hoverElement = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(hoverElement).perform();
        Thread.sleep(1000);
	}

}
