package practise_1;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class sibblingTraverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.gecko.driver", "/Users/hss/Documents/Softwares/Drivers/geckodriver");
		FirefoxDriver driver=  new FirefoxDriver();
		driver.manage().window().maximize();
//		Sibling - Parent to child traverse
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
//		driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).click();           // Sibling - Sibling 
//		driver.findElement(By.xpath("//header/div/button[1]")).click();           // Parent - Child
//		driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).click();           // Child - Parent
//		driver.findElement(By.xpath("//header/div/button[1]/parent::div")).click();           // Parent - Child
//		driver.findElement(By.xpath("//header/div/button[1]/parent::div/parent::header")).click();           // grandParent - parent - Child
		
	}

}
