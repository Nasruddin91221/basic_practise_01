import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.safari.SafariDriver;

public class Locators3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SafariDriver driver =new SafariDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		Sibling-child to parent traverse
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button")).getText());
//		This is the another way of travell from parent to child 
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());
		
		

	}

}
