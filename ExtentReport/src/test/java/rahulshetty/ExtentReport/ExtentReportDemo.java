package rahulshetty.ExtentReport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	
	ExtentReports  extent;
	@BeforeTest 
	public void config() {
//		Extent Reports, ExtentSparkReporter
		String path  = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("TestResults");
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Nasruddin");
		
		
	}
	
	
	
	
	@Test 
	public void initialDemo ()
	{
		ExtentTest test =extent.createTest("Initial Demo");
	System.setProperty("WebDriver.chrome.driver","C://chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("http://rahulshettyacademy.com");
	System.out.println(driver.getTitle());
//	test.fail("Result do not match" );
	extent.flush();
	
	
	}
	

}
