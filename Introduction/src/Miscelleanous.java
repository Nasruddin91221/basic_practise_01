import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Miscelleanous {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		long number = 9014313457L;
		// Initialize the SafariDriver
		WebDriver driver = new ChromeDriver();
		// Navigate to the Facebook login page
		driver.get("https://www.facebook.com/login/");
		// Find the input field by its actual ID and send the number as a String
		// Make sure to replace "actualInputFieldId" with the actual ID of the input
		// field
		driver.findElement(By.id("driver.find")).sendKeys(String.valueOf(number));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		int a = 5;
		getScreenShot(driver);

		// Optionally close the driver

	}

	public static void getScreenShot(WebDriver driver) throws IOException {
        // Capture a screenshot of the current page
		driver.get("http://google.com");
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(Src,new File("/Users/hss/Desktop/ScreenShot of selenium (Web)"));
        File dest = new File("/Users/hss/Desktop/ScreenShotOfSelenium.png");
        FileUtils.copyFile(src, dest);

	}

}
