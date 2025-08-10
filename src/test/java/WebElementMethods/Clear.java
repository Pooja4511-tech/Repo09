package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.com/");

        // Locate the search box
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));

        // Enter some text
        searchBox.sendKeys("Mobile Phones");

        Thread.sleep(2000); // just to observe before clearing

        // Clear the input field
        searchBox.clear();

        Thread.sleep(2000); // to observe the cleared state

        driver.quit();
    }
}
