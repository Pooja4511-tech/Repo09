package KeyboardActions;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

//Creat an object for robot class
//keyPress(KEyEvent class.static method)
//keyRealese(KEyEvent class.static method)
public class RobotClass {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  //    
		WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       //driver.get("https://www.amazon.in/");
       /*
       WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
       Thread.sleep(2000);
       
       search.sendKeys("mobiles", Keys.ENTER); */
       //Keys.ARROW_DOWN;
       
       driver.get("https://www.facebook.com/r.php?entry_point=login");
       WebElement day = driver.findElement(By.id("day"));
       day.click();
       
       Robot robo = new Robot();
       robo.keyPress(KeyEvent.VK_DOWN);
   robo.keyRelease(KeyEvent.VK_DOWN);
   Thread.sleep(2000);
   
   robo.keyPress(KeyEvent.VK_DOWN);
   robo.keyRelease(KeyEvent.VK_DOWN);
   
       
       
       
       
       
   
       
       
	}

}
