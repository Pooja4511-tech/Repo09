package svgTag;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class svgFacebook {

	public static void main(String[] args) throws Throwable{
		// TODO Auto-generated method stub
   //*[name()= 'svg' and @AN='AV']
		
		//Testcase  
			//go insta login page
			//click on facebook icon
			WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/");
		Thread.sleep(3000);
		WebElement svgIcon = driver.findElement(By.xpath("//*[name()='svg' and @aria-label='Log in to Facebook']"));
		svgIcon.click();
		
		//*[name()='svg' and  (@arial-label='Login in to Facebook)']
		
	}

}
