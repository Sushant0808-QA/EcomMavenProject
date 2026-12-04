	package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class login1 extends basePage{
	
	public login1 (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='email']")
	WebElement emaillog;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement passlog;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginclick;
	
	public void addemail(String email)
	{
		emaillog.sendKeys(email);
	}
	
	public WebElement getEmailElement()
	{
		return emaillog;
	}
	
	public void addpass(String password)
	{
		passlog.sendKeys(password);
	}
	
	public void clicklog()
	{
		loginclick.click();
	}
	
	

}
