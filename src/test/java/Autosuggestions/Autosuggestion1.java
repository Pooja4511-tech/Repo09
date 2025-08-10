package Autosuggestions;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion1 {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);

        // ✅ Correct locator for search box (ID should be inside quotes)
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
        Thread.sleep(2000); // wait for suggestions to load

        // ✅ Correct XPath for Amazon auto-suggestion rows
        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='s-suggestion-container']"));

        // ✅ Loop through and print non-empty suggestions
        for (WebElement row : rows) {
            String text = row.getText().trim();
            if (!text.isEmpty()) {
                System.out.println(text);
            }
        }

        driver.quit();
    }
}
