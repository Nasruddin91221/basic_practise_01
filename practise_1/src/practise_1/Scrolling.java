package practise_1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=2500");
//		Try to handle with Table Grids 
		List<WebElement> sum = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int total = 0;
		for (int i = 0 ; i<sum.size();i++)
		{
//		System.out.println(Integer.parseInt(sum.get(i).getText()));
			total =total+Integer.parseInt(sum.get(i).getText());
		}
		System.out.println(total);
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		int totalSum=Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		Assert.assertEquals(total, totalSum);
	}
	
}