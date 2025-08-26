package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;

public class ShippingOriginToDeparture extends SMIBaseclass{
	
	//To initialization web element
	   WebDriver driver;
		public ShippingOriginToDeparture(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		
		//WebElement
		
		@FindBy(xpath="//span[@class='float-right pt-2']")
		WebElement Quotationisdispaly;
		
		@FindBy(xpath="//span[@class='textCapital']")
		WebElement labelorigintodesignation;
	    
		@FindBy(xpath="//h6[@class='text-Link']")
		WebElement text;
		
		@FindBy(xpath="//a[@class='m-btn m-btn-theme font-weight-bold m-btn-radius text-uppercase']")
		WebElement bookbtn;
		
		
		//Action
		public boolean Quotations() {
			Quotationisdispaly.isDisplayed();
			return true;
		}
		public boolean logos() {
			
			labelorigintodesignation.isDisplayed();
			return true;
		}
		
		
		public void details() {
			
			List<WebElement>ele3=driver.findElements(By.xpath("//div[@class='card']"));
			ele3.get(0);
		}
        
		public void pricedetails() {
			
			List<WebElement>ele3=driver.findElements(By.xpath("//div[@class='card']"));
			ele3.get(1);
		}
		public void info() {
			
			List<WebElement>ele3=driver.findElements(By.xpath("//div[@class='card']"));
			ele3.get(2);
		}
		public boolean label() {
			
			text.isDisplayed();
			return true;
		}
		
		public void clickbtn() {
			
			bookbtn.click();
		}
		
}
