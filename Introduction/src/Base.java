import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		int j = 0;
		String[] wishList = { "Brocolli", "Cauliflower", "Cucumber" };
		// Navigate to the GreenKart Shopping page
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		for (int i = 0; i < products.size(); i++) {
			// Brocolli - 1 Kg
			// Cauliflower - 1 Kg
			// Cucumber - 1 Kg
			String[] item = products.get(i).getText().split("-");
			String fromattedList = item[0].trim();
			// format it to get actual vegetable name
			// check whether the item is extract in the wishList[ArrayList] or not
			// convert array to arrayList to search Easy
			List neededwishList = Arrays.asList(wishList);

			if (neededwishList.contains(fromattedList)) {
				j++;

				// click on add to cart
				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				if (j == 3)
				{
					break;
				}

			}
		}

	}

}
