package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;


public class SMIpage extends SMIBaseclass{
	
	WebDriver driver;
		//to initialization webelement
		public SMIpage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		//webelement repository
		
		@FindBy(linkText="Login")
		WebElement loginbtn;
	
		@FindBy(xpath="//input[@class='form-control'][1]")
	     WebElement UserNametxtBox;
		
		@FindBy(xpath="//input[@type='password']")
		 WebElement PasswordtxtBox;
	
		@FindBy(xpath="//button[@type='submit']")
		 WebElement submitbtn;
		
		public void loginclick() {
			

			loginbtn.click();
		}
        public void setuserpwdsmt() {
		
			
			UserNametxtBox.sendKeys(prop.getProperty("UserName"));
			PasswordtxtBox.sendKeys(prop.getProperty("Password"));
			submitbtn.click();
			
		}
     	}	


