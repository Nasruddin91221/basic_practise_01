package test;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//ITestLisners interface which implements TestNg Lisners 

public class Listeners implements ITestListener {
	
	@Override
	public void onTestStart(ITestResult result ){
		
	}
	@Override
	public void onTestSuccess(ITestResult result ){
		System.out.println("Successfully Executed the Listeners Pass code ");
	}
	@Override
	public void onTestFailure(ITestResult result ){
		//Screensgot code 
		//Response if API is failed
		System.out.println("Unfortunately fail your Pass code ");
	}
	@Override
	public void onTestSkipped(ITestResult result ){
		
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result ){
		
	}
	@Override
	public void onStart(ITestContext context ){
		
	}
	@Override
	public void onFinish(ITestContext context ){
		
	}

}
