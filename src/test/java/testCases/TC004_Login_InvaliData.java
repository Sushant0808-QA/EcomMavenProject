package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.MyAccount_page;
import pageObject.login1;
import testBase.BaseClass;

public class TC004_Login_InvaliData extends BaseClass {
	
	@Test (priority = 1, groups = {"Regression","master"})
	void open_loginpage1()
	
	
	{
		HomePage lp = new HomePage(driver);
		lp.clickmyaccount();
		lp.clicklogin();
		
		
	}
	
	@Test(priority = 2, groups = {"Regression","master"})
	void loginT()
	{
		login1 log = new login1(driver);
		
		log.addemail("Shelakesushant@gmail.com");
		log.addpass("sushant@0808ttt");
		log.clicklog();	
		
		MyAccount_page verify = new MyAccount_page(driver);
		Boolean confirm_acc = verify.my_account();
		
		Assert.assertEquals(confirm_acc, false );

}}
