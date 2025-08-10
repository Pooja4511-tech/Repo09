package Autosuggestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Snapdeal1stProductinfo {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.snapdeal.com/");
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='inputValEnter']")).sendKeys("headphones");
driver.findElement(By.className("searchformButton")).click();

WebElement firstProduct = driver.findElement(By.cssSelector(".product-tuple-listing .product-tuple-image"));
firstProduct.click();

for (String handle : driver.getWindowHandles()) {
    driver.switchTo().window(handle);
}

WebElement title = driver.findElement(By.cssSelector(".pdp-e-i-head"));
WebElement price = driver.findElement(By.cssSelector(".pdp-final-price"));
//WebElement delivery = driver.findElement(By.cssSelector(".delivery-date .avail-deli-title"));

System.out.println("Product Title: " + title.getText());
System.out.println("Price: ₹" + price.getText());
//System.out.println("Delivery Info: " + delivery.getText());







	}

}
