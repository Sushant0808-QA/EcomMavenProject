package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegistrationPage;
import testBase.BaseClass;

public class TC002_Staticregistartion extends BaseClass {
	
	@Test (priority = 1)
	public void openregistrpage()
	{
		HomePage sush = new HomePage(driver);
		
		sush.clickmyaccount();
		sush.clickregistar();
		sush.registrr_page();
		
		Assert.assertTrue(sush.registrr_page());

		
	}
	
	@Test(priority = 2, dependsOnMethods = {"openregistrpage"})
	void register ()
	{
		RegistrationPage sett = new RegistrationPage(driver);
		sett.setFname(RandomString());
		sett.setLname(RandomString());
		sett.setemail(For_email());
		sett.setnumber(randomNum());
		sett.setpass("Sushant@0808");
		sett.confirmpass("Sushant@0808");
		sett.privacy();
		sett.continueB();
			
	}
	


}
