package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount_page extends basePage{
	
	public  MyAccount_page (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath = "//h2[normalize-space()='My Account']")
	WebElement Header_displayed;
	
	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
	WebElement lnkLogout;
	
	
	
	public Boolean  my_account()
	{
		try {
		return (Header_displayed.isDisplayed());
		}
		catch (Exception e)
		{
			return false;
		}
		
	}
	
	public void clickLogout() {
		lnkLogout.click();

	}
	
	

}
