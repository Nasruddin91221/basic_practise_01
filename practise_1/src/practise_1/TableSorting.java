package practise_1;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TableSorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers/");
//		Click on the Column
		driver.findElement(By.xpath("//tr/th[1]")).click();
//		Capture all WebElements in List
		List<WebElement> elementsList = driver.findElements(By.xpath("//tr/td[1]"));
//		Capture text of all WebElements in List
//		Sort in the original list of step-3 - Sorted List 
		List<String> originalList = elementsList.stream().map(s -> s.getText()).collect(Collectors.toList());
//		Sort in the original list of step-3 - Sorted List 
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
//		Compare both original & Sorted List
		Assert.assertTrue(originalList.equals(sortedList));
//		Scan the name column with getText-> Rice -> Print the Price of the Rice
		List<String> price;
		do {
			List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
		price = rows.stream().filter(s -> s.getText().contains("Chocolate"))
				.map(s -> getPriceVeggie(s)).collect(Collectors.toList());
		price.forEach(a -> System.out.println(a));
		if(price.size()<1)
		{
		driver.findElement(By.cssSelector("[aria-label='Next']")).click();	
		}
		}while(price.size()<1);
	}

	private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceValue;
		
	}

}
