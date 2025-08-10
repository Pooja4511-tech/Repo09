package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Point;

public class getPositionXYCordinates {
//It returns a Point object from org.openqa.selenium.Point.



//getX() → X-coordinate (horizontal position)

//getY() → Y-coordinate (vertical position)


    public static void main(String[] args)  {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");
        

        // Locate login button
       WebElement  loginButton = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button"));

        // Get CSS values
       Point location = loginButton.getLocation();
       int x = location.getX();
       int y = location.getY();
       System.out.println(x);
       System.out.println(y);
        
    }
}
