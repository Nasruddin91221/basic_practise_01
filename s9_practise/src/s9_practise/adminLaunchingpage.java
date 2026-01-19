package s9_practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AdminLaunchingPage {

    public static void main(String[] args) {
        // Set the path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        // Initialize Chrome options
        ChromeOptions options = new ChromeOptions();
        
        // Add options if needed
        // options.addArguments("--headless"); // Example option

        // Initialize the WebDriver instance with options
        WebDriver driver = new ChromeDriver(options);

        // Navigate to the login page
        driver.get("http://staging.s9trucks.com/admin/login");

        // Perform login actions
        driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@id='mat-input-1']")).sendKeys("Admin@123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        // Print success message
        System.out.println("Login Successfully Done and Land on Dashboard");

        // Close the browser
        driver.quit();
    }
}
