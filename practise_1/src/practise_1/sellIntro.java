package practise_1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class sellIntro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Invoking Browser 
		// Chrome- ChromeDriver ->Methods close
		// Firefox-FirefoxDriver->Methods close  
		// Safari- SafariDriver ->Methods close
		// WebDriver methods + Class methods
		// Chromedriver.exe-> Chrome Browser Selenium Manager 
		// Step to invoke Chrome Driver 
		// Selenium Manager 
//		System.setProperty("webdriver.chrome.driver", "/Users/hss/Documents/Softwares/Drivers/chrome-headless-shell-mac-x64");
		//WebDriver driver = new ChromeDriver();
		//driver.get("https://rahulshettyacademy.com/");
		//System.out.println(driver.getTitle());
		//System.out.println(driver.getCurrentUrl());
		//driver.close();
		//driver.quit();

//		Firefox Launch 
		//geckodriver
		//webdriver.gecko.driver
		//System.setProperty("webdriver.gecko.driver", "/Users/hss/Documents/Softwares/Drivers/geckodriver");
		//WebDriver driver1=  new FirefoxDriver();
		//driver1.get("https://rahulshettyacademy.com/");
		//System.out.println(driver1.getTitle());
		//System.out.println(driver1.getCurrentUrl());
		//driver1.close();
		//driver1.quit();

//	MicrosoftvEdge Launch 
	//edgedriver
	//webdriver.edge.driver
		//System.setProperty("webdriver.edge.driver", "/Users/hss/Documents/Softwares/Drivers/edgedriver_mac64/msedgedriver");
		WebDriver driver2=  new EdgeDriver();		
		driver2.get("https://rahulshettyacademy.com/");
		System.out.println(driver2.getTitle());
		System.out.println(driver2.getCurrentUrl());
//		driver2.close();
//		driver2.quit();		
		
	


	}

}