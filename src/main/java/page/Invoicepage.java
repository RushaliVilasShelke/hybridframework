package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.SMIBaseclass;

public class Invoicepage extends SMIBaseclass{
	
	WebDriver driver;
	//to initialization webelement
	public Invoicepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//webelement repository
	@FindBy(xpath="//span[@class='float-right mt-2']")
	WebElement labelcheck;
	
	@FindBy(xpath="//button[@class='btn-proceed pull-right m-btn m-btn-theme font-weight-bold m-btn-radius text-uppercase']")
	WebElement processtopay;
	
	
	public boolean info1() {
		
	List<WebElement> lis=driver.findElements(By.xpath("//div[@class='card']"));
	lis.get(1).isDisplayed();
	return true;
	}
	public boolean info2() {
		
	List<WebElement> lis1=driver.findElements(By.xpath("//div[@class='card']"));
	lis1.get(2).isDisplayed();
	return true;
	}
	public boolean info3() {
		
	List<WebElement> lis2=driver.findElements(By.xpath("//div[@class='card']"));
	lis2.get(3).isDisplayed();
	return true;
	}
	public boolean info4() {
		
	List<WebElement> lis3=driver.findElements(By.xpath("//div[@class='card']"));
	lis3.get(4).isDisplayed();
	return true;
	}
	public boolean info5() {
		
	List<WebElement> lis4=driver.findElements(By.xpath("//div[@class='card']"));
	lis4.get(5).isDisplayed();
	return true;
	}
	public boolean info6() {
		
	List<WebElement> lis5=driver.findElements(By.xpath("//div[@class='card']"));
	lis5.get(6).isDisplayed();
	return true;
	}
	public void pay() {
		
		processtopay.click();
	}
	
	
	

}
