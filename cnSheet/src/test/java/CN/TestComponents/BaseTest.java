package CN.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;

	public WebDriver initializeDriver() throws IOException {

		Properties prope = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir")+ "//src÷/main//java//CN//resources//GlobalData.properties");
		prope.load(fis);
		String browserName = prope.getProperty("browser");
		if (browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();

		}

		else if ((browserName).equalsIgnoreCase("firefox")) {

		} else if ((browserName).equalsIgnoreCase("edge")) {
			System.setProperty("WebDriver.edge.driver", "edge.exe");
			WebDriver driver = new EdgeDriver();
		} else if ((browserName).equalsIgnoreCase("safari")) {

		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
		driver.manage().window().maximize();
		return driver;

	}
	
	public void launchApplication() throws IOException {
		 driver = initializeDriver(); 
		
	}

}
