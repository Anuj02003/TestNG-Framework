package TestNG_Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	
	public void onStart(ITestContext context) {                                    // this method execute only once before starting all the tests

		System.out.println("Test execution is started....");
		
	  }
	   
	public void onTestStart(ITestResult result) {                                 // this method is execute before starting any test method
	    
		System.out.println("Test Started....");
		
	  }
	
	public void onTestSuccess(ITestResult result) {                              // this method is execute whenever test method passed
		    
		System.out.println("Test Passed....");
		
		  }

	public void onTestFailure(ITestResult result) {                             // this method is execute whenever test method failed
		    
		System.out.println("Test Failed....");
		
		  }
	 
	public void onTestSkipped(ITestResult result) {                            // this method is execute whenever test method skiped
		   
		System.out.println("Test Skipped....");
		
		  }
	 
	public void onFinish(ITestContext context) {                              // this method is execute(only once) whenever all test method finished

		System.out.println("Test execution is completed....");
		
		  }
	 
}
