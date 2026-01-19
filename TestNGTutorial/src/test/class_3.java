package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Optional;

public class class_3 {
	
	
	@BeforeClass
	public void bfrClass() {
		System.out.println("Before Executing any method in Class");
		
	}
	@Test
	public void WebLoginCarLoan() {
//		Selenium
		System.out.println("WebLoginCarLoan");
		
	}
	
	@Test

	public void MobileLoginCarLoan() {
		
//		Appium
		System.out.println("MobileLoginCarLoan");
		
		
	}
	@AfterClass
	public void aftrClass() {
		System.out.println("After Executing any method in Class");
		
	}
	@Test(groups= {"Smoke"})

	public void MobileSignin() {
		
//		Appium
//		System.out.println("Mobile Signin");
		System.out.println("This is Smoke Test _03");
	}
	@Test(enabled=false)

	public void MobileSignout() {
		
//		Appium
		System.out.println("Mobile Signout");
		
	}

	@BeforeSuite
	public void bdSuite() {
		
		System.out.println("Allah Hu Akbar");
		
	}
	
	@Parameters({"URL"})
	@Test
	
	public void carLoan(String carLoan) {
//		System.out.println("www.carloan.com");
		System.out.println(carLoan);
		
	}
	
//This is the Optional one 
//	@Parameters({"URL"})
//	@Test
//	public void chkprm(@Optional("default.com") String Check) {
//	    System.out.println(Check);
//	    System.out.println("I'm Checking the Parameters link is working or not that's it ");
//	}

	
	@Test(dataProvider="getData")
	public void LoginAPICarLoan(String username,String password) {
		
//		Rest API Automation 
		System.out.println("LoginAPICarLoan");
		System.out.println(username);
		System.out.println(password);
	}
	@Test
	(dependsOnMethods= {"WebLoginCarLoan"})
	public void APITest() { 
		System.out.println("API Test Case");
	}
//	@BeforeMethod
//	public void bfMethod() {
//		System.out.println("I am a method, which will Execute before every test method in class_3 class ");
//	}
	
	
	@DataProvider
	public Object[][] getData() {
		//1st -Combination-username password good credit history =row
		//2nd -username , Password - no credit history
		//3rd -Fraudlent credit history
		Object[][] data =new Object[3][2];
		data[0][0]="firstusername";
		data[0][1]="firstpassword";
		//columns are nothing in the row but values for the particular combination(rows)
//		2nd set
		data[1][0]="secondusername";
		data[1][1]="secondpassword";
//		3rd Set
		data[2][0]="thirdusername";
		data[2][1]="thirdpassword";
		return data;
	}
	

}
