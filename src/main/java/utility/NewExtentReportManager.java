package utility;


import java.util.Date;


import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class NewExtentReportManager implements ITestListener{
	
	public static ExtentSparkReporter spark;
	public static ExtentReports extent;//combine result or usedto configure report
	public static ExtentTest test;
	
	
	
	public static void setExtent() {
		Date d = new Date();
		String date = d.toString().replace(":", "_");
		spark = new ExtentSparkReporter("./ExtentReport/" + date + ".html");
		spark.config().setDocumentTitle("Automation Reporter");//Title of report 
		spark.config().setReportName("Functional Testing"); //name of the report
		spark.config().setTheme(Theme.STANDARD);//choose theme of the report
		
	
		extent = new ExtentReports();
		extent.attachReporter(spark);

		
		  extent.attachReporter(spark);  
          extent.setSystemInfo("Computer Name", "Localhost");//setSystemInfo:method like a hashmap it take key and values
    	  extent.setSystemInfo("Environment", "QA");
    	  extent.setSystemInfo("Tester Name", "Rupali");
    	  extent.setSystemInfo("os", "Linux");
    	  extent.setSystemInfo("Browser name", "Chrome");
    	  
    	 
	

	}

	public static void endReport() {
		extent.flush();//save the report
		

	}
	

}
