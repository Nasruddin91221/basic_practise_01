import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class adminlogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://staging.s9trucks.com/admin/login");
		driver.findElement(By.id("mat-input-0")).sendKeys("admin");
		Thread.sleep(1000);
		driver.findElement(By.id("mat-input-1")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		System.out.println("Admin has logged in successfuly ");
		driver.findElement(By.cssSelector(".list-group")).click();
		Thread.sleep(1000);
		System.out.println("Admin had switch to truck page successfully");
		driver.findElement(By.xpath("//a[@routerlink='/admin/truck-category']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		Thread.sleep(3000);
//		driver.findElement(By.xpath("//input[@id='mat-input-4']']")).sendKeys("testingTruck1");
//		driver.findElement(By.xpath("//input[@id='mat-input-5']'")).sendKeys("This the the testing Description field");
//		driver.findElement(By.xpath("//input[@id='mat-input-4']']")).sendKeys("testingTruck1");			
//		driver.findElement(By.xpath("//input[@id='mat-input-5']']")).sendKeys("This the the testing Description field");
		

		
	}

}
