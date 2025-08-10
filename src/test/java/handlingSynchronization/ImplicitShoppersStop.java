package handlingSynchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitShoppersStop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.shoppersstop.com/biba-kriti-sanon-x-embroidered-polyester-round-neck-women-s-formal-wear-kurta-with-jacket/p-A24BI10476EEN/colorChange/A24BI10476EEN_GREEN");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
     driver.findElement(By.xpath("//input[@placeholder='Enter your PIN code']")).sendKeys("4222020");
     WebElement check = driver.findElement(By.xpath("//div[@class='text-xs font-medium text-blue-600 select-none md:select-text']"));
     
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
     wait.until(ExpectedConditions.elementToBeSelected(check));
     check.click();
     
     
	}

}
