package practise_1;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		int j = 0;
		String[] itemsNeeded = { "Brocolli", "Cauliflower", "Beetroot","Beans" };
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		for (int i = 0; i < products.size(); i++) {

//			Brocolli - 1 Kg
//			Brocolli[0] 		1 Kg[1]
			String[] name = products.get(i).getText().split("-");
			String formattedName = name[0].trim();
//			Format it(trim) to get Actual vegetable name 
//			Check weather names you extracted is present in the array or not-
//			Convert the Array into Array List to Easy Search 
			List itemsNeededList = Arrays.asList(itemsNeeded);
			if (itemsNeededList.contains(formattedName)) {
				j++;
//				Click on Add to Kart
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if (j ==itemsNeeded.length ) {
					break;
				}

			}

		}

	}
}