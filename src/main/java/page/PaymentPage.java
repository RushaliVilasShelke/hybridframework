package page;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Base.SMIBaseclass;

public class PaymentPage extends SMIBaseclass{
	
	WebDriver driver;
	//to initialization webelement
	public PaymentPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Direct Logout:
	//@FindBy(xpath="//div[@id='accordionSidenav']/a[contains(@href,'perform-logout')]")
	//WebElement logout;
	
	
	
	
		public boolean validatepaymode() {
	  
		
		List<WebElement> paymode= driver.findElements(By.xpath("//div[@class='card mb-4']"));
		paymode.get(0).isDisplayed();
		return true;
	   }

   public boolean validatepaymentinfo() {
	  
	List<WebElement> pay= driver.findElements(By.xpath("//div[@class='card mb-4']"));
	pay.get(1).isDisplayed();
	return true;
	    }
 
    
    //Direct Method Used:
  /*  public void validatelogout() {
    	 
    	logout.click();
    }*/
   
   //Validate BankDetails:
   
  public void verifybankdetails() {
	   
//locate bank details:
 WebElement AccountName = driver.findElement(By.xpath("//strong[text()='Account Name']"));
 WebElement Nameofbank = driver.findElement(By.xpath("//strong[text()='Name of The Bank']"));
 WebElement bankaccountno = driver.findElement(By.xpath("//strong[text()='Bank Account No']"));	  
 WebElement ifsccode = driver.findElement(By.xpath("//strong[text()='IFSC Code']"));	   
 WebElement branch = driver.findElement(By.xpath("//strong[text()='Branch']"));
 

 
//get text from element
     String  actualaccountname=AccountName.getText();
     String  actualnameofbank=Nameofbank.getText();
     String  actualbankaccountno=bankaccountno.getText();
     String  actualifsccode=ifsccode.getText();
     String  actualbranch=branch.getText();
     
  // Expected values
     String expectedAccountName = "Infinity Logistics & Supply Chain Pvt. Ltd.";
     String expectedNameofbank = "The South Indian Bank Limited";
     String expectedbankaccountno = "0157073000010776"; 
     String expectedifsccode = "SIBL0000157"; 
     String expectedbranch = "Bandra West"; 
     
   // Assertions
   Assert.assertEquals(actualaccountname, expectedAccountName, "accountname Mismatch");
   Assert.assertEquals(actualnameofbank, expectedNameofbank, " actualnameofbank Mismatch");
   Assert.assertEquals(actualbankaccountno, expectedbankaccountno, "bankaccountno Mismatch");  
   Assert.assertEquals(actualifsccode, expectedifsccode, "bankifsccode Mismatch");  
   Assert.assertEquals(actualbranch, expectedbranch, "bankbranch Mismatch");
   
 } 
  
  //validate header(Action)
   
  
  
	//MoveToElement:
	public void validatelogout() {
	//a[@href='../perform-logout']/span[contains(text(),' Logout']	
	WebElement moushover1=driver.findElement(By.linkText("VJ"));	
	WebElement moushover2=driver.findElement(By.xpath("//*[@id=\"navbarUl\"]/li[5]/ul/li[4]/a"));
	Actions act = new Actions(driver);
	act.moveToElement(moushover1).moveToElement(moushover2).click().build().perform();	
	
	}
	
	
}
  
