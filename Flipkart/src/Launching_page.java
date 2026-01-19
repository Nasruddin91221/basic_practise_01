import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launching_page {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		ChromeDriver driver=new ChromeDriver();
		 WebDriver driver1 = new ChromeDriver();
		 driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver1.get("https://www.ixigo.com/?utm_source=Google_Search&utm_medium=paid_search_google&utm_campaign=Ixigo_Brand&utm_source=google&utm_medium=paid_search_google&utm_campaign=ixigo_brand&gad_source=1&gclid=CjwKCAiA29auBhBxEiwAnKcSqjxsF7haJ7Nt8g-6n81CjlvdeZUfopwLezODa08ZPv-jmy3fP7eMeRoCNKcQAvD_BwE");
		 

		

	}

}
