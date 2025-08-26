package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Base.SMIBaseclass;

public class CargoInformationpage extends SMIBaseclass{
	
	  //To initialization web element
	   WebDriver driver;
		public CargoInformationpage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		
		//WebElement
		@FindBy(xpath="//select[@name='commodity.commodityId']")
		WebElement selectcommidity;
		
		@FindBy(xpath="//select[@name='bLType.blTypeId']")
		WebElement BLtPYE;
		
		public boolean displayQuotSummary() {
	    	   
	    	 List<WebElement> info=  driver.findElements(By.xpath("//div[@class='quote-left']"));
	    	 info.get(1).isDisplayed();
	    	 return true;
       }

		
		public void selectelementfromdrp(String selectcargocommity) {
			
			Select sel=new Select(selectcommidity);
			sel.selectByVisibleText(selectcargocommity);
		}
		
		public void blselect(String BL) {
			
			Select sel1=new Select(BLtPYE);
			sel1.selectByVisibleText(BL);
		}
		
         
		public void nextbtn() {
	    	   
	    	 List<WebElement> info=  driver.findElements(By.xpath("//button[@class='btnNext pull-right m-btn m-btn-theme font-weight-bold m-btn-radius text-uppercase']"));
	    	 info.get(0).click();
	       }

		
		
	
       }
