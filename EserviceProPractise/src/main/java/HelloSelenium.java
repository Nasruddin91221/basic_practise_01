import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HelloSelenium {
	public static void main(String[] args) {
//		Invoking the WebDriver 
		WebDriver driver = new ChromeDriver();
//		Navigates the url
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
//		get the title
		System.out.println(driver.getTitle());
//		Type of timeout for certain time by calling a method implictlyWait (GLOBALLY)
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Wait<WebDriver>wait = new WebDriverWait(driver,Duration.ofSeconds(3));
		WebElement revealed = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("")));
		driver.quit();
	}

}
