package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.MyAccount_page;
import pageObject.login1;
import testBase.BaseClass;

public class TC003_Login_using_propertiesfile extends BaseClass {
	
	@Test (priority = 1, groups = {"smoke","master"})
	void open_loginpage()
	
	
	{
		HomePage login_page = new HomePage(driver);
		
		login_page.clickmyaccount();
		login_page.clicklogin();
		
		
	}
	
	@Test(priority = 2,groups = {"smoke","master"})
	void login ()
	{
		login1 login = new login1(driver);
		
		login.addemail(p.getProperty("email"));
		login.addpass(p.getProperty("password"));
		
		//login.addpass(p.getProperty("password"));
		login.clicklog();
		
		MyAccount_page verify = new MyAccount_page(driver);
		Boolean confirm_acc = verify.my_account();
		
		Assert.assertEquals(confirm_acc, true);
		
	}
	
	
	
	
	
	

}
