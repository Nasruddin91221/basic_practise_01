package practise_1;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		Try to find out the links present in the page 	
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footerDriver = driver.findElement(By.id("gf-BIG"));
//		Try to find out the links present on the footer of the page 
		System.out.println(footerDriver.findElements(By.tagName("a")).size());
		WebElement columnDriver = footerDriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
//		Try to find out the links present in the 1st column of the footer of the page
		System.out.println(columnDriver.findElements(By.tagName("a")).size());
//		Try to find out the links present in the column of the footer of the page are click or not ?
		List<WebElement> links = columnDriver.findElements(By.tagName("a"));
		for (int i = 1; i < links.size(); i++) {
			String clickonlinkTab = Keys.chord(Keys.COMMAND, Keys.ENTER);
			links.get(i).sendKeys(clickonlinkTab);
			Thread.sleep(5000L);
		}//opens all the tabs
//			Try to check the next window the print the title
		Set<String> abc = driver.getWindowHandles();
		Iterator<String> it = abc.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());

		}
	}

}