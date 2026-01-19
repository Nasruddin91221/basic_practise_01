import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import com.github.javafaker.Faker;

public class Trucks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String Year = "2034";
		String Month = "11";
		String Date = "12";

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Admin Url for Login in Staging
		driver.get("http://staging.s9trucks.com/admin/login");
		// Admin User name
		driver.findElement(By.id("mat-input-0")).sendKeys("admin");
		Thread.sleep(1000);
		// Admin Password
		driver.findElement(By.id("mat-input-1")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
//		In Dashboard click on side menuBar for the list 
		driver.findElement(By.cssSelector(".list-group")).click();
//		Click on the Truck Sub-Module 
		driver.findElement(By.xpath("//a[@routerlink='/admin/trucks']")).click();
		Thread.sleep(2000);
//		Click on the Add Button in the trucks page
		driver.findElement(By.xpath("//button[.=' Add ']")).click();
		Thread.sleep(5000);
//		Create anew object to create a Truck number 
		Faker faker = new Faker();
		driver.findElement(By.xpath("//input[@formcontrolname='truck_number']")).sendKeys(faker.numerify("AP##NN####"));
		Thread.sleep(4000);

//		Click on the RC valid field to add the Current Date
//		driver.findElement(By.id("#mat-input-3")).click();
//		
//		
//		driver.findElement(By.cssSelector(".mat-focus-indicator.mat-calendar-period-button.mat-button.mat-button-base")).click();
//		driver.findElement(By.cssSelector(".mat-calendar-body-cell-content.mat-focus-indicator.mat-calendar-body-today")).click();
//		driver.findElement(By.xpath("//div[text()=' "+Year+" ']")).click();
//		driver.findElement(By.cssSelector(".mat-calendar-body-cell-content").get();
//				.get(Integer.parseInt(Month)-1).click();

//		driver.findElement(By.xpath("//div[text()=' "+Date+" ']")).click();
//		Click on the Home location field to add the Data
		driver.findElement(By.xpath("//input[@formcontrolname='home_location']")).sendKeys("Nellore");
		System.out.println("Printing the Home location by Hardcore");
	
		Thread.sleep(2000);
//		Click on the Make Name field to add the Truck Make Name
		driver.findElement(By.xpath("//input[contains(@formcontrolname,'make_name')]")).sendKeys("Tata");
		
		System.out.println("Printing the Truck make name by Hardcore");
  		
		Thread.sleep(2000);
//		Click on the Model field to add the Truck Model
		driver.findElement(By.xpath("//input[@formcontrolname='truck_model']")).sendKeys("Tata407");
		System.out.println("Printing the Truck Model by Hardcore");
  		
		Thread.sleep(2000);
//		Click on the MFG Year field to add the Truck MFG Year
		driver.findElement(By.xpath("//input[@formcontrolname='manufacture_year']")).sendKeys("2018");
		System.out.println("Printing the Truck MFG year by Hardcore");
  		
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//mat-select[@formcontrolname='truck_category']")).click();
//		List<WebElement> tc = driver.findElements(By.xpath("//span[normalize-space()='Fulltruck']"));
//		int count = tc.size();
//		for (int j = 0; j < count; j++) {
////			String texts = driver.findElements(By.xpath("//div[@id='mat-select-0-panel']")).get(j).getText();
//			String texts = driver.findElements(By.xpath("//span[normalize-space()='Fulltruck']")).get(j).getText();
//			System.out.println("List of Categories" + texts);
//			if (texts.contains("Fulltruck")) {
//				Thread.sleep(5000);
//				driver.findElements(By.xpath("//span[normalize-space()='Fulltruck']")).get(j).click();
//				Thread.sleep(5000);
//				break;
//
//			}
//
//		}
//
//		driver.findElement(By.xpath("//mat-select[@formcontrolname='truck_type']")).click();
//		List<WebElement> tt = driver.findElements(By.xpath("//span[normalize-space()='25 Tons']"));
//		int count1 = tt.size();
//		for (int k = 0; k < count1; k++) {
//			String texts1 = driver.findElements(By.xpath("//span[normalize-space()='25 Tons']")).get(k).getText();
//			System.out.println("List of truck Tons " + texts1);
//			if (texts1.contains("25 Tons")) {
//				Thread.sleep(5000);
//				driver.findElements(By.xpath("//span[normalize-space()='25 Tons']")).get(k).click();
//				Thread.sleep(5000);
//				break;
//
//			}
//
//		}
//		
//		driver.findElement(By.xpath("//mat-select[@formcontrolname='truckowner_id']")).click();
//		List<WebElement> to = driver.findElements(By.xpath("//span[normalize-space()='rajesh']"));
//		int count2 = to.size();
//		for (int k = 0; k < count2; k++) {
//			String texts2 = driver.findElements(By.xpath("//span[normalize-space()='rajesh']")).get(k).getText();
//			System.out.println("List of truck owners " + texts2);
//			if (texts2.contains("rajesh")) {
//				Thread.sleep(5000);
//				driver.findElements(By.xpath("//span[normalize-space()='rajesh']")).get(k).click();
//				Thread.sleep(5000);
//				break;
//
//			}
//
//		}

		// This function is to click on the present date in the Calendar
//		driver.findElement(By.xpath("//input[@id='mat-input-3']")).click();
//		List<WebElement> cmd = driver
//				.findElements(By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]"));
//		int count3 = cmd.size();
//		for (int l = 0; l < count3; l++) {
//			String texts3 = driver
//					.findElements(
//							By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]"))
//					.get(l).getText();
//			;
//			Thread.sleep(5000);
//			if (texts3.equals("29")) {
//				Thread.sleep(5000);
//				driver.findElements(
//						By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]")).get(l)
//						.click();
//				Thread.sleep(5000);
//				break;
//			}
//		}
	}
}
