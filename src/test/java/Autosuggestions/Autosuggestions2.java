package Autosuggestions;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestions2 {

    public static void main(String[] args) throws Throwable {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);

        //  Close login popup if present
        /*
        try {
            WebElement closeBtn = driver.findElement(By.xpath("//button[contains(text(),'✕')]"));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup not found.");
        }
        */
        


        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("mobi");
        Thread.sleep(2000); 

        List<WebElement> suggestions = driver.findElements(By.xpath("//ul[contains(@class,'_1sFryS')]/li"));

        // Loop and print suggestions
        for (WebElement suggestion : suggestions) {
            String text = suggestion.getText();
            System.out.println(text);
            		//.trim();
           /* if (!text.isEmpty()) {
                System.out.println(text);
            }
            */
        }

        driver.quit();
    }
}
