package script;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Base.baseUrl;
import pages.truckpage;



public class login extends baseUrl{
	@Test
	public  void adminLogin() throws IOException, InterruptedException, AWTException 
    {
	
//		 WebDriver driver=capabilities();
		truckpage signin = PageFactory.initElements(driver, truckpage.class);

		
		signin.selectTruck();
		
		 		
    }

}
