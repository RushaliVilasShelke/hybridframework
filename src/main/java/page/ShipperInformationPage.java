package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;
import utility.Utility;

public class ShipperInformationPage extends SMIBaseclass{
	
	  //To initialization web element
	   WebDriver driver;
		public ShipperInformationPage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
	   //WebElements
		@FindBy(xpath="//div[@class='sidebar-wrapper']")
		WebElement shipperinfosummaryquot;
		
		@FindBy(xpath="//input[@id='shpCargoRedinessDate']")
		WebElement shipinfodate;
		
		@FindBy(xpath="//input[@id='shpReferenceNo']")
		WebElement purchaseid;
		
		@FindBy(xpath="//div[@id='tab-third']/div/div/following-sibling::div/div/button[text()='Previous']")
		WebElement previousbutton;
		
		@FindBy(xpath="//button[@id='addNewShipperId']")
		WebElement addnewbtn;
		
		@FindBy(xpath="//input[@name='shipper.companyName']")
		WebElement entercmpnae;
		
		@FindBy(xpath="//input[@id='shipper.fullName']")
		WebElement enterpersonname;
		
		@FindBy(xpath="//input[@name='shipper.phoneNo']")
		WebElement enterno;
		
		@FindBy(xpath="//input[@name='shipper.emailAddress']")
		WebElement email;
		
				
		public boolean shiperingoquot() {
			
			shipperinfosummaryquot.isDisplayed();
			return true;
		}
		
		
		public void selectshipinfodate() {
			Utility.selectCurrentDate();
			shipinfodate.click();
			
			
		}
	    public void id(String PurchaseOrder) {
	    	
	    	purchaseid.sendKeys(PurchaseOrder);
	    	
	    }
	    public void select() {
	    	
	    List<WebElement> selecting=driver.findElements(By.xpath("//input[@class='form-check-input shipperId form-control']"));
	    selecting.get(0).click();
	    }
	    public void infobutton() {
	    	
		    List<WebElement> selecting=driver.findElements(By.xpath("//button[@type='button']"));
		    selecting.get(8).click();
		  }
	    public void previousbtn() {
	    	//Utility.scrolltopofpage();
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	    	previousbutton.click();
	    }
	    public void clickonbtn() {	   
	    	Utility.scrolltopofpage();
	    	addnewbtn.click();
	    	
	    }
	    public void entercompany(String ComapnyName) {
	    	entercmpnae.sendKeys(ComapnyName);
	    }
	    public void personname(String PersoncName) {
	    	
	    	enterpersonname.sendKeys(PersoncName);
	    }
	    public void enternunber(String PhoneNumber) {
	    	enterno.sendKeys(PhoneNumber);
	    }
	    public void emailid(String EmailAddress) {
	    	email.sendKeys(EmailAddress);
	    	
	    }
	    public void listofnxtbutton() {
	    	
	    	List<WebElement> listnxt=driver.findElements(By.xpath("//button[@type='button']"));
	    	listnxt.get(8).click();
	    }
	    
}
