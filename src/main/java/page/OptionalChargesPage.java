package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;

public class OptionalChargesPage extends SMIBaseclass{
	
	WebDriver driver;
	//to initialization webelement
	public OptionalChargesPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//webelement repository
	
	@FindBy(xpath="//div[@class='sidebar-widget textCapital']")
	WebElement checkchargeinfo;
	
	@FindBy(xpath="//label[@class='col-md-12 control-label']")
	WebElement checklabel;
	
	@FindBy(xpath="//button[@onclick='addQText()']")
	WebElement paybutton;
	
	public boolean infomention() {
		
		checkchargeinfo.isDisplayed();
		return true;
	}
	
    public boolean title() {
    	
    	List<WebElement> titlecheck=driver.findElements(By.xpath("//div[@class='col-md-12']"));
    	titlecheck.get(11).isDisplayed();
    	return true;
    }
    public boolean checklabel() {
		
		checklabel.isDisplayed();
		return true;
	}
	public void clickpaybutton() {
		
		paybutton.click();
	}
	
	
}
