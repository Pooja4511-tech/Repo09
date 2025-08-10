package BasicSeleniumTest5July;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC8VerifyPopup {

	public static void main(String[] args) throws Throwable{
// 1)Navigate to https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt
//2)click on try button (popup should appear)
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt");
		Thread.sleep(2000);
		driver.switchTo().frame("iframeResult");
		driver.findElement(By.xpath("//button[text()='Try it']")).click();

     
		Alert alert = driver.switchTo().alert();
		System.out.println("Prompt message: " + alert.getText());
		alert.sendKeys("Pooja");
		alert.accept();

	}

}
