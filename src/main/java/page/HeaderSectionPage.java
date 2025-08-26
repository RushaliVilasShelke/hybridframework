package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Base.SMIBaseclass;
import io.opentelemetry.sdk.metrics.data.Data;

public class HeaderSectionPage extends SMIBaseclass{
	
	WebDriver driver;
	//to initialization Webelement
	public HeaderSectionPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//WebElement repository
	@FindBy(xpath="//a[contains(text(),'Home')]")
	WebElement footerhome;
	
	//WebElement for Contact us page:
	
	@FindBy(xpath="//a[contains(text(),'Contact Us')]")
	WebElement clickoncontact;
	
	@FindBy(xpath="//input[@id='contactUsFirstName']")
	WebElement firstnav;
	
	@FindBy(xpath="//input[@id='contactUsLastName']")
	WebElement lastnav;
	
	@FindBy(xpath="//input[@placeholder='Enter Mobile No...']")
	WebElement mobilen;
	
	@FindBy(xpath="//input[@name='contactUsEmailId']")
	WebElement eid;
	
	@FindBy(xpath="//select[@id='queriesId']")
	WebElement selectcontactinfo;
	
	@FindBy(xpath="//textarea[@id='contactUsMessage']")
	WebElement messg;
	
	@FindBy(xpath="//button[@id='contactUsBtn']")
	WebElement entersend;
	
	@FindBy(xpath="//b[contains(text(),'Thank you for your query. Our customer service executive will revert shortly!')]")
	WebElement validatecontactinfomesg;
	
	@FindBy(xpath="//a[@class='btn']")
	WebElement backbtn;
	
	//Actions
	public boolean footerimg() {
 List<WebElement> icons = driver.findElements(By.xpath("//div[@class='foot-icon']//img[contains(@alt,'insta') or contains(@alt,'facebook') or contains(@alt,'linkedin') or contains(@alt,'youtube')]"));
		
 for (WebElement ic : icons) {
     if (!ic.isDisplayed()) {
         return false;
     }
	}
 return true;
}
	public boolean add() {
	List<WebElement>footeradd=driver.findElements(By.xpath("//a[@target='_blank']"));
	footeradd.get(0).isDisplayed();
	return true;
	
	} 
	public void navigatehomepage() {
		
		footerhome.click();
		driver.navigate().back();
	}
	
	public boolean emailaddres() {
		
	List <WebElement> email=	driver.findElements(By.xpath("//a[contains(text(),'info@shipmyindia.com')]"));
	 email.get(1).isDisplayed();
	 return true;
	
	}
	
	
	public void contact(String contactfirstname,String contactLastName,String contactmobilenumber,String contactemailid) {
		
		
//	    String users[]=data.split(",");
//	    clickoncontact.click();
//	    firstnav.sendKeys(users[0]);
//	    lastnav.sendKeys(users[0]);
         
		

		
		
		clickoncontact.click();
		firstnav.sendKeys(contactfirstname);
		lastnav.sendKeys(contactLastName);
		mobilen.sendKeys(contactmobilenumber);
		eid.sendKeys(contactemailid);
		}
    public void selectcntinfo(String contactreferedto) {
		
		Select conselect=new Select(selectcontactinfo);
		conselect.selectByVisibleText(contactreferedto);
	}
    
	public void entermesg(String contactmesg) {
		messg.sendKeys(contactmesg);
		entersend.click();
	}
	public boolean valiadtethankyoumesg() {
		
		validatecontactinfomesg.isDisplayed();
		return true;
	}
	public void backclick() {
		
		backbtn.click();
	}
}	
