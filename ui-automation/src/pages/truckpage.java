package pages;

import java.io.IOException;


import pageObjects.truckpageObject;

public class truckpage extends truckpageObject{
	
	public truckpage() {
		super(driver);
		
	}

	public boolean selectTruck() throws  InterruptedException, IOException  {
		
		
		   username.sendKeys(username());
		    password.sendKeys(password());
		    login.click();
		    Thread.sleep(10000);
//			String url=driver.getCurrentUrl() ;
		
		
		
		
		
		
		
		
		
		
     	   return true;


	
	}

}
