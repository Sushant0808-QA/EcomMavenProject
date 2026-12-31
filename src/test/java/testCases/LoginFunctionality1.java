package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.loginForAllCase;
import testBase.BaseClass2;
import testBase.BaseClassPractice;

public class LoginFunctionality1 extends BaseClass2 {

	@Test(priority = 1, groups = { "sanity", "master", "Regression" })
	void TC_LF_001() {
		loginForAllCase lgn = new loginForAllCase(driver);

		lgn.ClickMyAcc();
		lgn.ClickOpenLogin();
		lgn.AddEmailAddress("shelakesushant11@gmail.com");
		lgn.Addpassword("Sushant@0808");
		lgn.clickloginbutton();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.getLogoutButton()));

		String exp_result = "My Account";

		if (exp_result.equalsIgnoreCase(lgn.CheckMyaccount())) {
			lgn.clicklogoutbutton();

			Assert.assertTrue(true);
			
			Assert.assertTrue(true);


		}

		else {
			Assert.assertTrue(false);
		}
	}

	@Test(priority = 2, groups = { "Regression" })
	void TC_LF_002()

	{
		loginForAllCase lgn = new loginForAllCase(driver);

		lgn.ClickMyAcc();
		lgn.ClickOpenLogin();
		lgn.AddEmailAddress("xyzabc123@gmail.com");
		lgn.Addpassword("xyzabc123");
		lgn.clickloginbutton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.waitforerror()));

		lgn.checkErrorMessage();

		Assert.assertEquals(true, lgn.checkErrorMessage());

	}

	@Test(priority = 3, groups = { "master", "Regression" })
	void TC_LF_003() {
		loginForAllCase lgn = new loginForAllCase(driver);

		driver.navigate().refresh();
		lgn.ClearEmailAddress();
		lgn.ClearPassword();
		lgn.AddEmailAddress(p.getProperty("invalidemail"));
		lgn.Addpassword(p.getProperty("password"));
		lgn.clickloginbutton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.waitforerror()));

		lgn.checkErrorMessage();

		Assert.assertEquals(true, lgn.checkErrorMessage());

	}

	@Test(priority = 4, groups = { "master", "Regression" })
	void TC_LF_004() {
		loginForAllCase lgn = new loginForAllCase(driver);
		lgn.ClearEmailAddress();
		lgn.ClearPassword();
		lgn.AddEmailAddress(p.getProperty("email"));
		lgn.Addpassword(p.getProperty("invalidPass"));
		lgn.clickloginbutton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.waitforerror()));

		lgn.checkErrorMessage();

		Assert.assertEquals(true, lgn.checkErrorMessage());
	}

	@Test(priority = 5, groups = { "master", "Regression" })
	void TC_LF_005() {
		loginForAllCase lgn = new loginForAllCase(driver);

		lgn.ClearEmailAddress();
		lgn.ClearPassword();
		lgn.AddEmailAddress("");
		lgn.Addpassword("");
		lgn.clickloginbutton();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.waitforerror()));

		lgn.checkErrorMessage();

		Assert.assertEquals(true, lgn.checkErrorMessage());

	}
	
	@Test(priority = 6, groups = { "master", "Regression" })
	void TC_LF_006()
	{
		
		loginForAllCase lgn = new loginForAllCase(driver);
		lgn.ClickMyAcc();
		lgn.ClickOpenLogin();
		
		if(lgn.ForgotPasswordLinkAvailable()==true)
		{
			Assert.assertTrue(true);
			
			lgn.ClickOnForgotPasswordLink();
		}
		
		else
		{

			System.out.println("Forgot Password Link not available");
			Assert.assertTrue(false);
}
		
		if(lgn.VerifyForgotPasswordPage()==true)
		{
			Assert.assertTrue(true);
			
		}
		
		else
		{
			System.out.println("forgot password page not open");
			Assert.assertTrue(false);

			
		}

		
		
	}

}
