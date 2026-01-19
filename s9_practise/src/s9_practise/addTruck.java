package s9_practise;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import com.github.javafaker.Faker;
import com.relevantcodes.extentreports.LogStatus;

public class addTruck {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://staging.s9trucks.com/admin/login");

		driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@id='mat-input-1']")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("Login Successfully Done and Land on DashBoard");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='d-flex w-100 justify-content-center align-items-center']")).click();
		System.out.println("Switch to Trucks Successfully Done");
		driver.findElement(By.xpath("//a[@routerlink='/admin/trucks']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='mat-input-76']")).sendKeys("AB12CD3456");
		driver.findElement(By.xpath("//input[@id='mat-input-78']")).sendKeys("Nellore");
		driver.findElement(By.xpath("//input[@id='mat-input-79']")).sendKeys("Tata");
		driver.findElement(By.xpath("//input[@id='mat-input-80']")).sendKeys("Tata407");
		driver.findElement(By.xpath("//input[@id='mat-input-81']")).sendKeys("2021");
		driver.findElement(By.xpath("//input[@id='mat-input-81']")).sendKeys("2021");
		
		
		
		
		
		
		
		
	
//		public boolean addTrucks() throws  InterruptedException, IOException  {
//		 	com.relevantcodes.extentreports.ExtentTest test = extent.startTest("Trucks");
//		    Thread.sleep(5000);
//		    Faker faker = new Faker();
//		   
//		   
//		if(pt.contains("Trucks Add")){
//			   Thread.sleep(3000);
//		    String truckno = faker.numerify("ABC##EFG");
//		     Thread.sleep(5000);
//		   return true;
//
//		}
//		public boolean addTrucksCategory() throws  InterruptedException, IOException  {
//	     	com.relevantcodes.extentreports.ExtentTest test = extent.startTest("Trucks");
//	        Thread.sleep(5000);
//	       truckcategory.click();
//	       List<WebElement> tc = selecttruckcategory;
//			int count = tc.size();
//
//			
//			for (int j = 0; j < count; j++) {
//				String texts = selecttruckcategory.get(j).getText();
//	    		log.info("truck categry opens"+texts);
//	    		if (texts.contains("FullTruck")) {
//					
//					Thread.sleep(5000);
//					selecttruckcategory.get(j).click();
//					Thread.sleep(5000);
//					break;
//
//				}
//				
//			}
//
//			return true;
//		}
//		public boolean addTrucksType() throws  InterruptedException, IOException  {
//	     	com.relevantcodes.extentreports.ExtentTest test = extent.startTest("Trucks");
//	        Thread.sleep(5000);
//	        trucktype.click();
//	       List<WebElement> tc = selecttrucktype;
//			int count = tc.size();
//
//			
//			for (int j = 0; j < count; j++) {
//				String texts = selecttrucktype.get(j).getText();
//	    		log.info("truck type opens"+texts);
//	    		if (texts.contains("38 Tons")) {
//					
//					Thread.sleep(5000);
//					selecttrucktype.get(j).click();
//					Thread.sleep(5000);
//					break;
//
//				}
//				
//			}
//
//			return true;
//		}
//		public boolean addTrucksOwner() throws  InterruptedException, IOException  {
//	     	com.relevantcodes.extentreports.ExtentTest test = extent.startTest("TrucksOwner");
//	        Thread.sleep(5000);
//	        truckowner.click();
//	       List<WebElement> tc = selecttruckowner;
//			int count = tc.size();
//
//			
//			for (int j = 0; j < count; j++) {
//				String texts = selecttruckowner.get(j).getText();
//	    		log.info("truck owner opens"+texts);
//	    		if (texts.contains("Nasruddin")) {
//					
//					Thread.sleep(5000);
//					selecttruckowner.get(j).click();
//					Thread.sleep(5000);
//					break;
//
//				}
//				
//			}
//
//			return true;
//		}
//		driver.findElement(By.xpath("//img[@class='close-icons']")).click();
//		Thread.sleep(2000);
//
//		
//		
//
//	}
//	

}
	}
