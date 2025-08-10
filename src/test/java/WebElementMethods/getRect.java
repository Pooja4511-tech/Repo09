package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getRect {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Pooja");
        driver.findElement(By.xpath("//input[@name='password']"));
        
        
        Rectangle rect  = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button")).getRect();

        // Get position and size in one shot
        //Rectangle rect = loginButton.getRect();

        System.out.println("X Position: " + rect.getX());
        System.out.println("Y Position: " + rect.getY());
        System.out.println("Height: " + rect.getHeight());
        System.out.println("Width: " + rect.getWidth());

        driver.quit();
    }
}
