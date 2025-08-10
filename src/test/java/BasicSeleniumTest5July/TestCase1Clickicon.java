package BasicSeleniumTest5July;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1Clickicon {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");
        String mainWindow = driver.getWindowHandle();

        WebElement fbLink = driver.findElement(By.linkText("Facebook"));
        fbLink.click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String handle : allWindows) {
            if (!handle.equals(mainWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        Thread.sleep(3000); // Optional: replace with explicit wait if needed
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Pooja@gmail.com");
        driver.findElement(By.xpath("//input[@id='_r_16_']")).sendKeys("poojashind");

        System.out.println("Facebook login popup tested successfully.");
        driver.quit();
}
}


