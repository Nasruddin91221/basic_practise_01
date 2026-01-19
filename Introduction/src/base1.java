import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class base1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		// Expected items in cart
		String[] itemsNeeded = { "Cucumber", "Brocolli", "Cauliflower", "Beetroot", "Carrot" };
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Wait up to 10 seconds
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("h4.product-name")));
		Thread.sleep(5000);
		addItems(driver, itemsNeeded);
//		In java we can create a method without creating object of a class as well
//		base1 b=new base1();
//		b.addItems(driver, itemsNeeded);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(" button.promoBtn")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='promoInfo'])[1]")));
		System.out.println(driver.findElement(By.xpath("(//span[@class='promoInfo'])[1]")).getText());
	}

	public static void addItems(WebDriver driver, String[] itemsNeeded) {
		int j = 0;

		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		for (int i = 0; i < products.size(); i++) {
//			Brocolli - 1 Kg
			String[] name = products.get(i).getText().split("-");
			String formattedName = name[0].trim();
			// Format it to get actual vegetable name
			// check whether name you extracted is present in array or not.
			// convert array into array list for easy search.
			List itemsNeededList = Arrays.asList(itemsNeeded);
			if (itemsNeededList.contains(formattedName)) {
				j++;
				// Click on Add to cart
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				// 3Times
				if (j == itemsNeeded.length) {
					break;
				}
			}
		}

	}

}