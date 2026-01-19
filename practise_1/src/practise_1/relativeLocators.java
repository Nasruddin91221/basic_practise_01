package practise_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class relativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice");
		WebElement nameEditBox =driver.findElement(By.cssSelector("[name='name']"));
		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		WebElement dateofBirth =driver.findElement(with(By.xpath("//label[@for='dateofBirth']")));
		driver.findElement(with(By.tagName("input")).below(dateofBirth)).click();
		WebElement iceCream = driver.findElement(with(By.xpath("//label[text()='Check me out if you Love IceCreams!']")));
		driver.findElement(with(By.tagName("input")).toLeftOf(iceCream)).click();
		WebElement rdb=driver.findElement(with(By.id("inlineRadio1")));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(rdb)).getText());

	}

}
