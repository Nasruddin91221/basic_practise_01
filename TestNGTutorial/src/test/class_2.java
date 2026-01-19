package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

@Test
public class class_2 {
	public void Demo3() {
		System.out.println("Welcome Mister");
	}
	@BeforeTest
	public void prerequiste() {
		
		System.out.println("Alhamdu Lillah i'm the First");
	
	}
	@Test(groups= {"Smoke"})
	public void smash() {
		System.out.println("This is Smoke Test _02");
	}

}
