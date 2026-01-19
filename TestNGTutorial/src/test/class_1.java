package test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class class_1 {
	@AfterMethod
	public void afMethod() {
		System.out.println("I am a method, which will Execute after every test method in class_1 class ");
	}

	@Test(groups= {"Smoke"})
	public void Demo() {
		
		System.out.println("Hi World");
		System.out.println("This is Smoke Test _01");
	}
	@AfterSuite
	public void afSuite() {
		System.out.println("Walla habibi");
	}
	
	@Parameters({"URL", "APIKey/usrname"})
	@Test
	public void Demo2(String homeLoan, String key) {
	    System.out.println("Bye World");
	    System.out.println(homeLoan);
	    System.out.println(key);
	}

	@AfterTest
	public void lastExecution() {
		System.out.println("Shukur Alhamdu Lillah i'm the Still Executing");
		
	}
	
	
}
