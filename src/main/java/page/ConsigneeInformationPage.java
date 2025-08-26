package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Base.SMIBaseclass;
import utility.Utility;

public class ConsigneeInformationPage extends SMIBaseclass{
	
	 //To initialization web element
	   WebDriver driver;
		public ConsigneeInformationPage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
	   //WebElements
		
		public void clickoncheckbox() {
	List<WebElement> ls=driver.findElements(By.xpath("//input[@id='addressId']"));
	ls.get(2).click();
		}
		
		@FindBy(xpath="//div[@class='sidebar-wrapper']")
		WebElement consigneepageinfo;
		
		@FindBy(xpath="//div[@id='tab-fourth']/div/div/div[4]/div/button[text()='Previous']")
		WebElement prev;
		
		@FindBy(xpath="//button[@id='addNewAddressId']")
		WebElement addconsignbtn;
		
		@FindBy(xpath="//input[@id='consignee.consigneeName']")
		WebElement fullname;
		
		@FindBy(xpath="//input[@id='consignee.mobileNo']")
		WebElement mobileno;
		
		@FindBy(xpath="//input[@name='consignee.address.addressLine1']")
		WebElement add1;
		
		@FindBy(xpath="//input[@id='consignee.address.zipCode']")
		WebElement pincode;
		
		@FindBy(xpath="//input[@id='consignee.address.cityName']")
		WebElement city;
		
		@FindBy(xpath="//select[@id='countryId']")
		WebElement country;
		
		@FindBy(xpath="//select[@id='stateId']")
		WebElement state;
		
		@FindBy(xpath="//input[@id='newConsigneeGSTNoId']")
		WebElement gstno;
		
		@FindBy(xpath="//input[@id='consignee.iecNo']")
		WebElement iecno;
		
		@FindBy(xpath="//input[@id='consignee.panNo']")
		WebElement panids;
		
		public boolean pagedisplay() {
			consigneepageinfo.isDisplayed();
			return true;
		}
		public void nxtconsigneepage() {
			
			List<WebElement> ls1=driver.findElements(By.xpath("//button[@type='button']"));	
			ls1.get(12).click();
		} 
		
		public void prvbtn() {
			Utility.scrolltopofpage();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
			prev.click();
		}
		
		
		public void btnconsignee() {
			Utility.scrolltopofpage();
			addconsignbtn.click();
		}
		public void fullname(String fullName) {
			
			fullname.sendKeys(fullName);
			
		}
		public void mobile(String Phone) {
			mobileno.sendKeys(Phone);
		}
		public void address(String Address) {
			
			add1.sendKeys(Address);
		}
		
		public void enterpin(String pincodes) {
			
			pincode.sendKeys(pincodes);
		}
		public void cityname(String cityname) {
			city.sendKeys(cityname);
		}
		public void countryselecountry(String countrys) {
			
			Select Ctry=new Select(country);
			Ctry.selectByVisibleText(countrys);
					
			
		}
		public void selectstate(String State) {
			
			Select stat=new Select(state);
			stat.selectByVisibleText(State);
		} 
		public void no(String Gstno) {
			
			gstno.sendKeys(Gstno);
			
		}
		public void iecnumber(String IECno) {
			iecno.sendKeys(IECno);
		}
		public void pan(String panid) {
			panids.sendKeys(panid);
		}
		public void clickbtn() {
			List<WebElement> clklogin=driver.findElements(By.xpath("//button[@type='button']"));
			clklogin.get(12).click();
			
		}

}
