import java.time.Duration;

import org.openqa.selenium.safari.SafariDriver;

public class WindowActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SafariDriver driver =new SafariDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://google.com");
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.navigate().back();
		driver.navigate().forward();
		

	}

}
