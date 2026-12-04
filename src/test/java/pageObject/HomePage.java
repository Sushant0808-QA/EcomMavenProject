package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends basePage {
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement myaccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement registar;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement login;
	
	@FindBy(xpath= "//h1[text()='Register Account']")
	WebElement regstr_page;
	
	
	
	public void clickmyaccount()
	{
		myaccount.click();
		
	}
	
	public void clickregistar()
	{
		registar.click();
		
	}
	
	public void clicklogin()
	{
		login.click();
	}
	
	public boolean registrr_page()
	{
		return regstr_page.isDisplayed();
	}
	
	
	
	

}
