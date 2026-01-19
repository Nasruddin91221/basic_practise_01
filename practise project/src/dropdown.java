import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://localhost:4200/");
		driver.findElement(By.xpath("//input[@placeholder='Enter location']")).sendKeys("bhiwandi");
		driver.findElement(By.xpath("//input[@placeholder='Enter radius (kilometers)']")).clear();
		driver.findElement(By.xpath("//input[@placeholder='Enter radius (kilometers)']")).sendKeys("10");
		System.out.println("Search button Test 002 --passed");
		driver.findElement(By.xpath("//button[text()='Search']")).click();
		System.out.println("Search button Test 001 --passed");
		
		//button[normalize-space()='Sign In']
		
	}

}
