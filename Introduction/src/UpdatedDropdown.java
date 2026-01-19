import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.safari.SafariDriver;

public class UpdatedDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		SafariDriver driver =new SafariDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://google.com");
		driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		System.out.println("Before click Add adults button ");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		for(int i=1;i<5;i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println("After click Add adults button ");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		

	}

}

//Using While Loop for click to add 5 Adults(4 times) in static dropdown. 
//int i=1;
//while(i<5) {
//	driver.findElement(By.id("hrefIncAdt")).click();
//	i++;
//	
//}
//
//driver.findElement(By.id("btnclosepaxoption")).click();		
//Using for Loop for click to add 5 Adults(4 times) in static dropdown.