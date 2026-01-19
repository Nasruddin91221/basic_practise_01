//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.safari.SafariDriver;

public class SellIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Invoking Browser
		//ChromeDriver driver=new ChromeDriver();
		//System.setProperty("webdriver.chrome.driver", "/Users/hss/Documents/Softwares/Drivers/chromedriver");
		WebDriver driver =new FirefoxDriver();
		System.setProperty("webdriver.chrome.driver", "/Users/hss/Documents/Softwares/Drivers/geckodriver");
		//SafariDriver driver =new SafariDriver();
//		WebDriver driver = new EdgeDriver();
//		System.setProperty("webdriver.edge.driver", "/Users/hss/Documents/Softwares/Drivers/edgedriver_mac64/msedgedriver");
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();

	}

}
