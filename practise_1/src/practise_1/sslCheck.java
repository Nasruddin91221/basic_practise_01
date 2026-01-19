package practise_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class sslCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		FirefoxOptions options = new FirefoxOptions();
//		ChromeOptions options= new ChromeOptions(); 
		EdgeOptions options = new EdgeOptions();
		options.setAcceptInsecureCerts(true);
//		WebDriver driver = new ChromeDriver(options);
//		FirefoxDriver driver = new FirefoxDriver(options);
		WebDriver driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		
		driver.get("https://expired.badssl.com");
		System.out.println(driver.getTitle());
		

	}

}
