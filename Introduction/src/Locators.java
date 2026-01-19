import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "/Users/hss/Documents/Softwares/Drivers/chromedriver-mac-x64 /chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("rahulshetty");
		driver.findElement(By.name("inputPassword")).sendKeys("Hello World");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("John@rsa.com");
		//Finding the Locator with the help of Xpath - index with attribute
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("John@gmail.com");
//		Thread.sleep(1000);
		//Finding the Locator with the help of Css - index
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("John@gmail.com");
		Thread.sleep(1000);
		//Finding the Locator with the help of traverse from Parent to child with Xpath tags
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9966665760");
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
//		Finding the Locator with the help of traverse from Parent to child with css tags
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Nasruddin");
		// Regular Expression for the css Dynamic value 
		driver.findElement(By.cssSelector("input[type*='Pass']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
//		driver.findElement(By.cssSelector(".go-to-login-btn")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("chkboxOne")).click();
//		Regular Expression for the xpath Dynamic value 
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();

	}

}
