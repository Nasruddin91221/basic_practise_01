package test;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class class_4 {
//	@Test(groups= {"Smoke"})
	@Test
	public void WebLoginHomeLoan() {
//		Selenium
		System.out.println("WebLoginHomeLoan");
//		System.out.println("This is Smoke Test _04");
	}
	
	@Test

	public void MobileLoginHomeLoan() {
		
//		Appium
		System.out.println("MobileLoginHomeLoan");
		
	}
	@Test

	public void LoginAPIHomeLoan() {
		
//		Rest API Automation 
		System.out.println("LoginAPIHomeLoan");
		Assert.assertTrue(false);
	}

}
