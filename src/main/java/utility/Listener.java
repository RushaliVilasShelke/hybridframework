package utility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;




public class Listener  implements ITestListener{
 //2 way to implement listener class
	
	/*method:1.class Listener implements ITestListner{
		
		ITestListner:default method create body is not created
		we can not change definition
	}
	
	method:2.
	class Listner extends TestListnerAdapater{
		
		TestListnerAdapater-it is predefined class already it is in testng
		note:whatever method in ITestListner same method in TestListnerAdapater class
		//baseinterface:ITestListner-already implement by another class in testng which is
		ITestListnerAdapter class
		whatever method in ITestListner all method are implemented in
		
		whatever method in TestListnerAdapater we override this method in mylistener/listner
		class
		1.Note:Whenever test run listner class always trriger.==completed
		2.note:listner class trigger directly from test cases(if we donot have testng.xml file then directly
		from test class we trigger the listner class) not used this appraoch beacuse if we have 
		multiple test so manually enter the path of listner with listner annotation we used approachh xml approac

	   //We used one listner class through out the project because post action:(pass/fail/skiped)
	    should be same of all test case classes or method
	    
	    //purpose of listner class to generate the report
	    //post action: after execution is completed based upon the result we will perform certain
	    //activity they are called post action
	    
	   
	   onces we get the post action then we generate the report-after execution completed then report 
	   created
	
	}*/
	
	//every method should be interface default while implementing it should be public
	//onstart method execute only onces
	

  
	
	public void onStart(ITestContext context) {
	    
		System.out.println("Test execution is started.....");
	
	  }
	//multiple time for multiple test methods
	
	public void onTestStart(ITestResult result) {
	    
		System.out.println("Test started.....");
	  }
	
	public void onTestSuccess(ITestResult result) {
		
		
		
		System.out.println("Test passed....");
		
	  }
	public void onTestFailure(ITestResult result) {
		
		
		  }
		
	  
	
	public void onTestSkipped(ITestResult result) {
		
		System.out.println("Test skipped.....");
	  }
	
	//this method execute only onces
	public void onFinish(ITestContext context) {
		
		System.out.println("Test execution is completed.....");
		
	  }
	
}
