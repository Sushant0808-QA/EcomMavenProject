package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class RegistrationPage extends basePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@name='firstname']")
	WebElement firstname;

	@FindBy(xpath = "//input[@name='lastname']")
	WebElement lastname;

	@FindBy(xpath = "//input[@name='email']")
	WebElement email;

	@FindBy(xpath = "//input[@name='telephone']")
	WebElement number;
 
	@FindBy(xpath = "//input[@name='password']") 
	WebElement password;

	@FindBy(xpath = "//input[@name='confirm']")
	WebElement confirmpass;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement privacypolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement submit;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement acntconfirm;
	

	

	public void setFname(String Fname) {
		firstname.sendKeys(Fname);
	}

	public void setLname(String Lname) {
		lastname.sendKeys(Lname);
	}

	public void setemail(String emails) {
		email.sendKeys(emails);
	}

	public void setnumber(String phone) {
		number.sendKeys(phone);
	}

	public void setpass(String pwd) {
		password.sendKeys(pwd);
	}

	public void confirmpass(String pwd) {
		confirmpass.sendKeys(pwd);
	}

	public void privacy() {
		privacypolicy.click();
	}

	public void continueB() {
		submit.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return (acntconfirm.getText());
		} catch (Exception e) {
			return (e.getMessage());

		}

	}
	
	
	

}
