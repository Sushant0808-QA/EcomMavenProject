	package testCases;
	
	import org.testng.Assert;
	import org.testng.annotations.Test;
	
	import pageObject.HomePage;
	import pageObject.RegistrationPage;
	import testBase.BaseClass;
	
	
	public class TC001_AcntRegistration extends BaseClass {
		
		@Test (groups = {"smoke", "master"})
		public void acntreg()
		{
			logger.info("**Starting AcntRegistration_test_case**");
			
			try {
			HomePage hp=new HomePage(driver);
			hp.clickmyaccount();
			logger.info("click on my account");
			
			hp.clickregistar();	
			logger.info("click on registar button");
	
			
			RegistrationPage reg = new RegistrationPage(driver);
			
			logger.info("provide customer details");
			reg.setFname(RandomString());
			reg.setLname(RandomString());
			reg.setemail(For_email());
			reg.setnumber(randomNum());
			
			reg.setpass("Sushant@0808");
			reg.confirmpass("Sushant@0808");
			
			reg.privacy();
			reg.continueB();
			
			logger.info("Validation expected message");
			
			String confirm_message = reg.getConfirmationMsg();
			Assert.assertEquals(confirm_message, "Your Account Has Been Created!");
			}
			catch (Exception e)
			{
				logger.error("test failed");
				logger.debug("debug logs..");
				Assert.fail();
			}
			
			logger.info(" test case finished");
			
			
			
		}
	
	}
