package practise_1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Actions a = new Actions(driver);
		WebElement move = driver.findElement(By.cssSelector(".H6-NpN._3N4_BX"));
		a.moveToElement(driver.findElement(By.cssSelector(".Pke_EE"))).click().keyDown(Keys.SHIFT).sendKeys("motorolla").doubleClick().build().perform();
//		Moves to Specific element 
		a.moveToElement(move).contextClick().build().perform();
//		Drag and Drop 
		

	}

}
//package practise_1;
//
//import java.util.ArrayList;
//
//import org.testng.annotations.Test;
//
//public class Streams {
////	Count the number of Starting with Alphabets in a list 
//	
//	ArrayList<String> names = new ArrayList<String>();
//	@Test
//	public void regular() {
//		names.add("Mahesh");
//		names.add("Kadhir");
//		names.add("Jasmine");
//		names.add("Vinodh");
//		names.add("Aanandh");
//		int count = 0;
//		for (int i = 0; i < names.size(); i++) {
//			String actual = names.get(i);
//			if (actual.startsWith("A")) {
//				count++;
//			}
//		}
//		System.out.println(count);
//	}
//}
