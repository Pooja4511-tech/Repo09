package SampleTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Run2 {
@Test
public void check3() {
	System.out.println("3rd menthod ===");
	WebDriver driver = new ChromeDriver();
	driver.get("https://mvnrepository.com/artifact/org.testng/testng/7.10.2");
}
@Test
public void check4() {
	System.out.println("4th method =====");
    WebDriver driver = new ChromeDriver();
    driver.get("https://www.facebook.com/");
}
}
