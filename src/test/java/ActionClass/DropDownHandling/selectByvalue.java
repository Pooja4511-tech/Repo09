package DropDownHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectByvalue {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://www.facebook.com/r.php?entry_point=login");
  Thread.sleep(3000);
  //bday
  WebElement day = driver.findElement(By.id("day"));
  Select bday = new Select(day);
  bday.selectByValue("7");
  Thread.sleep(3000);
  //month
  WebElement month = driver.findElement(By.id("month"));
  Select bmonth = new Select(month);
  bmonth.selectByValue("7");
  Thread.sleep(3000);
  //Year
  WebElement year = driver.findElement(By.id("year"));
  Select byear = new Select(year);
  byear.selectByValue("1997");
  //Gender
  
  driver.findElement(By.xpath("//label[text()='Custom']")).click();
  WebElement display = driver.findElement(By.id("preferred_pronoun"));
  Select customOpt = new Select(display);

  customOpt.selectByValue("2");
  
  
  
  
	}

}
