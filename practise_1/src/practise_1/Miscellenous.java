package practise_1;

import java.io.File;
import java.io.IOException;

import org.codehaus.plexus.util.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Miscellenous {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
//		driver.manage().deleteCookieNamed("sessionExpire");
//		click on any link
//		loginpage- verify login url
		
		driver.get("https://www.facebook.com/login/");
		driver.findElement(By.id("email")).sendKeys("9014313457");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("82227786");
		
		driver.findElement(By.id("loginbutton")).click();
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("/Users/hss/Documents/screenShots//screenshot.png"));
		

	}

}
