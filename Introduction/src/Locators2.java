import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;

public class Locators2 {
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name="Nasruddin";
//		System.setProperty("webdriver.chrome.driver","/Users/hss/Documents/Softwares/Drivers/chromedriver-mac-x64 /chromedriver");
//		WebDriver driver = new ChromeDriver();
//		WebDriver driver =new FirefoxDriver();
//		System.setProperty("webdriver.chrome.driver","/Users/hss/Documents/Softwares/Drivers/geckodriver");
//		WebDriver driver = new EdgeDriver();
//		System.setProperty("webdriver.edge.driver","/Users/hss/Documents/Softwares/Drivers/edgedriver_mac64/msedgedriver");
		SafariDriver driver =new SafariDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String password=getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.tagName("p")).getText());;
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+ name +",");
		driver.findElement(By.xpath("//*[text()='Log Out']")).click();
		Thread.sleep(1000);
		driver.quit();
		
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String Passwordtext = driver.findElement(By.cssSelector("form p")).getText();
//		Please use temporary password 'rahulshettyacademy' to Login.
//		0th index-Please use temporary password 
//		1st index-'rahulshettyacademy' to Login. to Login.
		String [] passwordArray= Passwordtext.split("'");
//		passwordArray[1].split("");
//		String [] passwordArray2= Passwordtext.split("'");
		String password= passwordArray[1].split("'")[0];
//		0th index-rahulshettyacademy
//		1st index- to Login.
		return password;
		
	}
	

}
