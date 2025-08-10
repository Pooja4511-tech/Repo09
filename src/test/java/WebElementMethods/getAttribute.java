package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//it allows you to fetch the value of any HTML attribute (like placeholder, aria-label, name, type, etc.) from a web element.
public class getAttribute {

    public static void main(String[] args) throws Throwable {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");
        Thread.sleep(2000);

        // Locate elements
        WebElement usernameField = driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
        WebElement passwordField = driver.findElement(By.xpath("//input[@aria-label='Password']"));
        WebElement loginButton = driver.findElement(By.xpath("//button/div[text()='Log in']/parent::button"));

        // Enter data
        usernameField.sendKeys("Pooja");
        passwordField.sendKeys("asjksdkl");

        // Get attribute values
        String placeholder = usernameField.getAttribute("aria-label");
        String inputType = passwordField.getAttribute("type");
        String buttonClass = loginButton.getAttribute("class");

        // Print the attributes
        System.out.println("Username Field aria-label: " + placeholder);
        System.out.println("Password Field type: " + inputType);
        System.out.println("Login Button class: " + buttonClass);

        // Submit the login form
        loginButton.submit();

        driver.quit();
    }
}
