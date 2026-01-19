import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class AutosuggestiveDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		SafariDriver driver =new SafariDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://google.com");
		driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(1000);
		List<WebElement>options=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		//By using Enhanced forLoop we are iterating and try to find the India
		for(WebElement option:options) {
			if(option.getText().equalsIgnoreCase("india"))
			{
				option.click();
				break;
			}
			
		}
		
		

	}

}
