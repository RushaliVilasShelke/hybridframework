package Base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterSuite;



public class SMIBaseclass {

	//1st property
	public static WebDriver driver;
			
	public static Properties prop;
			
	//2nd property
	public  static void init()  {
				
		try {
		prop=new Properties();
		FileInputStream file = new FileInputStream("config.properties");
		prop.load(file);
		 ChromeOptions options = new ChromeOptions();
		 Map<String, Object> prefs = new HashMap<>();
		// Disable autofill features (including address saving)
	      prefs.put("autofill.profile_enabled", false); // Disable address autofill
	      prefs.put("profile.default_content_setting_values.autofill", 2); // Block autofill prompts (Chrome 115+)

	      // (Optional) Also disable password prompts if needed
	      //prefs.put("credentials_enable_service", false);
	      //  prefs.put("profile.password_manager_enabled", false);

	        options.setExperimentalOption("prefs", prefs);



	    driver=new ChromeDriver(options);
	   
					
		}catch(Exception e){
		e.printStackTrace();
		System.out.println("Config File is missing");
	    }
				
    
     
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//driver.manage().timeouts().pageLoadTimeout(25,TimeUnit.SECONDS);
	driver.get(prop.getProperty("url"));
	
	}
	
	@AfterSuite
	public void tearDown() {
		driver.quit();
	}

	
}
