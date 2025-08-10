package SampleTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Run1 {
@Test
public void check1() {
	System.out.println("1st menthod ===");
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.instagram.com/");
}
@Test
public void check2() {
	System.out.println("2nd method =====");
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
}
}
