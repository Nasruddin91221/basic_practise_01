package practise_1;

import org.openqa.selenium.firefox.FirefoxDriver;

public class windowActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver=  new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.navigate().back();
		driver.navigate().forward();
		

	}

}
