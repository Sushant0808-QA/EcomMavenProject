package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginForAllCase extends basePage {
	
	
	public loginForAllCase (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath = "//span[text()='My Account']")
	WebElement MyAccount;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement OpenLogin;
	
	@FindBy (xpath = "//input[@id='input-email']")
	WebElement EmailAddress;
	
	@FindBy (xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy (xpath = "//input[@value='Login']")
	WebElement Loginbutton;
	
	@FindBy (xpath = "//div[@class='list-group']/child::a[text()='Logout']")
	WebElement logoutbutton;
	
	@FindBy (xpath ="//a[text()='Continue']")
	WebElement continue1;
	
	@FindBy (xpath="//div[@id='content']/child::h2[text()='My Account']")
	WebElement Myaccount;
	
	@FindBy (xpath = "//div[normalize-space()='Warning: No match for E-Mail Address and/or Password.']")
	WebElement InvalidEmailPassError;
	
	@FindBy (xpath = "//input[@id='input-password']/following-sibling::a[text()='Forgotten Password']")
	WebElement ForgotPasswordLink;
	
	@FindBy (xpath = "//h1[text()='Forgot Your Password?']")
	WebElement ForgotPasswordPage;
	
	
	public void ClickMyAcc ()
	{
		MyAccount.click();
	}
	
	public void ClickOpenLogin()
	{
		OpenLogin.click();
	}
	
	public void AddEmailAddress(String email)
	{
		EmailAddress.sendKeys(email);
	}
	
	public void ClearEmailAddress()
	{
		EmailAddress.clear();
	}
	
	public void ClearPassword()
	{
		password.clear();
	}
	public void Addpassword(String pass)
	{
		password.sendKeys(pass);
		
	}
	
	public void clickloginbutton()
	{
		Loginbutton.click();
	}
	
	public void clicklogoutbutton()
	{
		logoutbutton.click();
		continue1.click();
	}
	
	public WebElement getLogoutButton()
	{
		return logoutbutton;
	}
	
	public WebElement getcontinue1()
	{
		return continue1;
	}
	
	public String CheckMyaccount()
	{
		return Myaccount.getText();
	}
	
	public WebElement waitforerror()
	{
		return InvalidEmailPassError;
		
	}
	
	public Boolean checkErrorMessage()
	{
		return InvalidEmailPassError.isDisplayed();
	}
	
	public Boolean ForgotPasswordLinkAvailable()
	{
		return ForgotPasswordLink.isDisplayed();
	}
	
	public void ClickOnForgotPasswordLink()
	{
		ForgotPasswordLink.click();
	}
	
	public Boolean VerifyForgotPasswordPage()
	{
		return ForgotPasswordPage.isDisplayed();
	}
	
	
		

}
