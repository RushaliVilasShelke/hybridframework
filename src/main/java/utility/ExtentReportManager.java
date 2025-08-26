
package utility;

import java.io.File;
import java.util.Date;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportManager implements ITestListener{
	
//	//extentreport is third party report selenium not supported here we used thrid party dependency
//	//generate extend report using listner class
//	//three classes used 1.extentsparkreporter 2.extentsreport 3.extenttest--provided by extent report
//	//extentsparkreporter-responsible for ui (how its look like)/dark theme or standard theme and where 
//	//we display information,location of this information(it detail with the ui of the report)colour of 
//	//the report alignement
//	
//	//Extent report--populate some common information (who execute the test cases tester name,in which 
//	// browser executing the test cases,or in which operating system executing the test cases,project name
//	//module name)
	
	//extent test---updating the status in the report/attach screenshot in the report
	
       public  ExtentSparkReporter sparkReporter;//UI of the report
       public  ExtentReports extent;//populate common info on the report
       public  ExtentTest test;//creating test case entries in the report and update status of the test method
     
       
       
     //onstart:the time of initializing the test cases,when i initization test run at that time we have
      //to create a report template not update results or entires just create the the ui of the report
       
      public void onStart(ITestContext context) {
   	   
   	      Date d = new Date();
  		 String date = d.toString().replace(":", "_");
      //  sparkReporter = new ExtentSparkReporter("./ExtentReport" + date + ".html");
    	sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+"/Report/"+date+".html");//Specific location
    	
   	     //sparkReporter = new ExtentSparkReporter("./Report/.html");
  		//Desktop.getDesktop().browse(new File("reports/extent-report.html").toURI());
	      sparkReporter.config().setDocumentTitle("Automation Reporter");//Title of report 
    	  sparkReporter.config().setReportName("Functional Testing"); //name of the report
    	  sparkReporter.config().setTheme(Theme.STANDARD);//choose theme of the report
    	  
    	  extent=new ExtentReports();
    	  extent.attachReporter(sparkReporter);  
          extent.setSystemInfo("Computer Name", "Localhost");//setSystemInfo:method like a hashmap it take key and values
    	  extent.setSystemInfo("Environment", "QA");
    	  extent.setSystemInfo("Tester Name", "Rupali");
    	  extent.setSystemInfo("os", "Linux");
    	  extent.setSystemInfo("Browser name", "Chrome");
    	  
  }  
   	  
       public void onTestSuccess(ITestResult result) {
   		
	    test=extent.createTest(result.getName());//create a new entry in the report
	    test.log(Status.PASS, "Test case Passed is:"+result.getName());//UPDATE STATUS P/F/S		
   	  } 
      
       public void onTestFailure(ITestResult result) {
     		
      	test=extent.createTest(result.getName());//create a new entry in the report
      	test.log(Status.FAIL, "Test case FAILED is:"+result.getName());//UPDATE STATUS P/F/S	
      	test.log(Status.FAIL, "Test case FAILED cause is:"+result.getThrowable());//getthrowable: give the error message
		   System.out.println(result.getName());

		   String pathString=null;
					try {
						pathString ="."+ Utility.ScreenShot(result.getName());
					} catch (Exception e) {
						e.printStackTrace();
					}
					   test.addScreenCaptureFromPath(pathString);
					   
					  }
       
       public void onTestSkipped(ITestResult result) {
    		
         	test=extent.createTest(result.getName());//create a new entry in the report
	        test.log(Status.SKIP, "Test case Skipped is:"+result.getName());//UPDATE STATUS P/F/S	
        	
        	 
        }  
 	  
       public void onFinish(ITestContext context) {    
    	   
      
  		  extent.flush();//flush :-whatever create so far everything update here.
       	
      }     
  	         	   
}  
     
       


