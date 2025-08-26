package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.SMIBaseclass;
import utility.Utility;


public class shippingLinePage extends SMIBaseclass{
	
	
	   //To initialization web element
	   WebDriver driver;
		public shippingLinePage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		
		//WebElement
		
		@FindBy(xpath="//img[@src='../img/download-2.gif']")
	     WebElement img;
		
		//@FindBy(xpath="//a[@href='#']//button[@name='send'][1]")
		//WebElement clickonbooknow ;
		
		//@FindBy(xpath="//div[@class='form-action']//a[@href='#']/following::button[@name='send'][2]")
		//WebElement button;
		
		@FindBy(xpath="//h1[@class='Noofratesbtn']")
		WebElement NoOfButtonRates;
		
//		@FindBy(xpath="//span[normalize-space()='Via / Transhipment']")
//		WebElement selectfilter;
		
		@FindBy(xpath="//label[@class='form-check-label']//span[contains(text(),'Additional Ocean freight')]")
	    WebElement checkLabel1;
		
		@FindBy(xpath="//label[@class='form-check-label']//span[contains(text(),'Origin Charges')]")
		WebElement checkLabel2;
		
		@FindBy(xpath="//label[@class='form-check-label']//span[contains(text(),'Ocean Freight and Surcharges')]")
		WebElement checkLabel3;
		
		@FindBy(xpath="//label[@class='form-check-label']//span[contains(text(),'Destination Charges')]")
		WebElement checkLabel4;
		
		@FindBy(xpath="//label[@class='form-check-label']//span[contains(text(),'Additional Charges')]")
		WebElement checkLabel5;
		
		//@FindBy(xpath="//div[@id='0detailsDiv-2168']//div[@class='quote-left']//i[@class='col-1 fa fa-caret-down showMainDetails']")
		//WebElement dropdown;
		
//		@FindBy(xpath="//button[@onclick='showRatesBasedOnPriority(2);']")
//		WebElement showmoreelement;
		
		@FindBy(xpath="//button[@data-target='#myModallogin']")
		WebElement AfterFiltering;
		
		
	 //Action
		
		public boolean img() {
			img.isDisplayed();
			return true;
		}
//		public void clickonbooknowbutton() {
//	List<WebElement> ele=driver.findElements(By.xpath("//div[@class='form-action']/a"));
//		ele.get(0);	//button.click();
//			
//		}
		public boolean button() {
			
			NoOfButtonRates.isDisplayed();
			return true;
		}
		public void filter() {
		List<WebElement> dse=driver.findElements(By.xpath("//input[@class='form-check-input additional-filter']"));
		dse.get(2).click();
		}
				
		public boolean labelcheck1() {
			
			checkLabel1.isDisplayed();
			return true;
			
		}
        public boolean labelcheck2() {
			
        	checkLabel2.isDisplayed();
			return true;
			
		}
       public boolean labelcheck3() {
			
    	   checkLabel3.isDisplayed();
			return true;
			
		}
       public boolean labelcheck4() {
			
    	   checkLabel4.isDisplayed();
			return true;
			
		}
       public boolean labelcheck5() {
			
    	   checkLabel5.isDisplayed();
			return true;
			
		}
       public void dropdownbutton() {
    	  List <WebElement> ele2=driver.findElements(By.xpath("//i[@class='col-1 fa fa-caret-down showMainDetails'] "));
    	    ele2.get(0);
    	   //dropdown.click();
    	   
       }
//     public void showmoreshipline() {
//    	   
//    	   
//    	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//    	// Wait until loading text disappears
//    	wait.until(ExpectedConditions.invisibilityOfElementLocated(
//    	    By.xpath("//div[@class='form-action']/a]")));
//    	  
//    	/*   List<WebElement> ele=driver.findElements(By.xpath("//div[@class='form-action']/a"));
//   		ele.get(1);*/
//    	   //showmoreelement.click();
//}
       	
      public void loadpage() {
    	  
    	  
    	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    	  wait.until(ExpectedConditions.invisibilityOfElementLocated(
    	      By.xpath("//span[contains(text(),'Data is loading, please wait...')]")
    	  ));
    	  
      } 
       
		public void afterfilter()  {
			
		     Utility.scrolltopofpage();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;

			for (int i = 0; i < 2; i++) {  // scroll up 2 times
			    js.executeScript("window.scrollBy(0, -500);");
			}
		
		
//			List<WebElement> eleafterfilter=driver.findElements(By.xpath("//button[@class='mt-2 m-btn btn-lg m-btn-theme m-btn-radius']"));
//		
//			eleafterfilter.get(1).click();	
			
			AfterFiltering.click();
			
			
		}
		

}
