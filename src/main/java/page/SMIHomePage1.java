package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;
import utility.Utility;

public class SMIHomePage1 extends SMIBaseclass {
	
	//To initialization web element
	   WebDriver driver;
		public SMIHomePage1(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		//webElement repository
		
				@FindBy(xpath="//img[@class='img-width']")
				WebElement logo;
				
				//@FindBy(xpath="//input[@id=Vidhi.j@altius.cc'sourcePortIdundefined']")
				//WebElement originport;
				
				@FindBy(xpath="//div[@class='inner-addon left-addon white-arrow sourceInputpadding sourcrInp']//span[@class='input-group-addon dropdown-toggle']")
				WebElement arrowport;
				
				@FindBy(xpath="//a[normalize-space()='Ahmedabad (kandla port)']")
				WebElement selectportelement;
		    	
				@FindBy(xpath="//div[@class='inner-addon left-addon white-arrow destinationInp PaddingLeft']//span[@class='input-group-addon dropdown-toggle']")
				WebElement arrowdesg;
				
				@FindBy(xpath="//input[@id='destinationPortIdundefined']/following-sibling::ul/li[@data-value='Algeciras']")
				WebElement selectarrowdesg;
				
				
				
				//@FindBy(xpath="//input[@id='destinationPortIdundefined']")
				//WebElement destinationport;
				
				
				
				@FindBy(xpath="//input[@name='departureDateFrom']")
				WebElement departuredate ;
				//select date 4
				
				
	///////////////////////////////////////////////////////////////////////////////
				
				@FindBy(xpath="//input[@name='departureDateTo']")
				WebElement departurefrom ;
				//11
				
				@FindBy(xpath="//i[@class='fa fa-angle-down']")
				WebElement arrowbutton1;
				
				@FindBy(xpath="//input[@id='cargoWeightFcl']")
				WebElement inputenter;
				@FindBy(xpath="//button[@id='fclShipmentTypeBtn']")
				WebElement okaybutton;
				
				@FindBy(xpath="//button[@id='startshippingsubmit']")
				WebElement clickonsip;
				
				public void selectorigin() {
					Utility.scrollIntoView(selectportelement);
					selectportelement.click();
				}
				
				
				//Action
				
				public boolean logoCheck() {
					   
					   boolean status = logo.isDisplayed();
					   return status;

		         }
				public void origin() {
					
					arrowport.click();
					selectportelement.click();
					
				
				}
                public void designation() {
					
                	arrowdesg.click();
                	selectarrowdesg.click();
                	
					
				
				}
                public void date() {
                	Utility.selectCurrentDate();
                	departuredate.click();
                	
                }
                public void from() {
                	
                	departurefrom.click();
                } 
				public void  shipment(String Number ) {
					arrowbutton1.click();
			
					inputenter.sendKeys(Number);
					okaybutton.click();
					
					
					
				}
				public void clickship()  {
					Utility.explicit(10, clickonsip);
					clickonsip.click();
					
				}
				
				
                
}

