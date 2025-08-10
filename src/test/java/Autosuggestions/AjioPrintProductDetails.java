package Autosuggestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AjioPrintProductDetails {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.ajio.com/");
Thread.sleep(3000);
driver.findElement(By.xpath("//input[@aria-label ='Search Ajio']")).sendKeys("Kurtas");
driver.findElement(By.xpath("//button[@type='submit']")).click();


WebElement priceExpand = driver.findElement(By.xpath("//span[text()='price' or text()='Price']"));
priceExpand.click();
Thread.sleep(2000);

// Click on the ₹500 - ₹1000 filter checkbox
WebElement priceFilter = driver.findElement(By.xpath("//label[contains(text(),'Rs.500-1000')]"));
priceFilter.click();

//  // Step 4: Select a product and open its detail page
WebElement firstProduct = driver.findElement(By.xpath("//div[@style='height: 580px; left: 0px; position: absolute; top: 0px; width: 323px;']"));
firstProduct.click();

/*

//Step 5: Switch to new tab and extract info
for (String windowHandle : driver.getWindowHandles()) {
    driver.switchTo().window(windowHandle);
}
*/
// Wait for product detail page to load
WebElement productName = driver.findElement(By.xpath("//h1[@class='prod-name']"));



    WebElement productPrice = driver.findElement(By.xpath("//div[@class='prod-sp']"));
    
    List<WebElement> sizes = driver.findElements(By.xpath("//div[@class='size-variant-block']"));

    System.out.println("Product Name: " + productName.getText());
    System.out.println("Price: ₹" + productPrice.getText());
    System.out.print("Available Sizes: ");
    for (WebElement size : sizes) {
        System.out.print(size.getText() + " ");
    }
	}

}
