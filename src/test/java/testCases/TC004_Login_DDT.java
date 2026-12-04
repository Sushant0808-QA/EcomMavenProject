package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.MyAccount_page;
import pageObject.login1;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC004_Login_DDT extends BaseClass {
	
	@Test (dataProvider= "LoginData", dataProviderClass= DataProviders.class)
	void Login_dataDT(String email, String password, String expectedResult)
	{
		logger.info("**** Starting TC_003_LoginDDT *****");

		try {
        HomePage login_page = new HomePage(driver);
		
		login_page.clickmyaccount();
		login_page.clicklogin();
		
        login1 log = new login1(driver);
		log.addemail(email);
		log.addpass(password);
		log.clicklog();	
		
		MyAccount_page Myaccount = new MyAccount_page(driver);
		Boolean confirm_acc = Myaccount.my_account();
		
		/* Login success = valid = pass
		 * Login unsuccess = valid = fail
		 * 
		 * login success = invalid = fail
		 * login unsuccess = invalid = pass
		 */
		
		if(expectedResult.equalsIgnoreCase("Valid"))
		{
			if (confirm_acc== true)
			{
				Myaccount.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		

		
		if(expectedResult.equalsIgnoreCase("Invalid"))
		{
			if (confirm_acc== true)
			{
				Myaccount.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
			
		}
		}
		catch(Exception e)
		{
			Assert.fail("An exception occurred: " + e.getMessage());

		}
		
		logger.info("**** Finished TC_003_LoginDDT *****");

	
	
			}	}
