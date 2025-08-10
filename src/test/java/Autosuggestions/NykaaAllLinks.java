package Autosuggestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NykaaAllLinks {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
  /*testcase4
1)navigate to nykaa
2)locate all the link and print on the console
3)if the link (text) containing brands click on that 
*/
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.nykaafashion.com/");
		Thread.sleep(2000);
		List<WebElement> links = driver.findElements(By.tagName("a"));
		Thread.sleep(2000);
		for(WebElement Link: links) {
			String text = Link.getText();
			 
			 if (!text.isEmpty()) {
	                System.out.println(text);
	            }

	            // Check for link containing "Brand" (case-insensitive match)
	            if (text.toLowerCase().contains("brand")) {
	                System.out.println("Clicking on: " + text);
	                Link.click();
	                break; // Stop after clicking the first matching link
	            }
	        }

		}
		
		
		
	}


