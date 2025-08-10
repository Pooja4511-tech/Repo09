package takeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class takeSSFileType {

	public static void main(String[] args) throws IOException, Throwable {
		// TODO Auto-generated method stub
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
  driver.get("https://excalidraw.com/");
  Thread.sleep(2000);
  
  
  //1. typecasting
  TakesScreenshot ts = (TakesScreenshot)driver;
  //2. store ss in temp location
  
  File temp = ts.getScreenshotAs(OutputType.FILE);
  
 //3. store temp ss in permenant 
  File perm = new File("./Screenshots/excalidraw.png");
  
  //4. copy 
  FileHandler.copy(temp, perm);
  
  
  
		
		
	}

}
