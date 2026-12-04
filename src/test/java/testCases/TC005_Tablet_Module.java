package testCases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.Tablest_Module;
import pageObject.login1;
import testBase.BaseClass;

public class TC005_Tablet_Module extends BaseClass {
	
	@Test(priority=1)
	void login()
	{
		HomePage openLoginPage = new HomePage(driver);
		
		openLoginPage.clickmyaccount();
		openLoginPage.clicklogin();
		
		login1 loginAcc = new login1(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement emailwait = wait.until(ExpectedConditions.visibilityOf(loginAcc.getEmailElement()));
		
	    loginAcc.addemail(p.getProperty("email"));
		loginAcc.addpass(p.getProperty("password"));
		loginAcc.clicklog();
		
		
	}
	
	@Test(priority=2)
	void Add_To_Cart()
	{
		Tablest_Module TbM = new Tablest_Module(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(TbM.Wait_tablet_link1()));
		
		TbM.tablet_page();
		if (TbM.Wait_tablet_link()==true)
		{
			System.out.println("product available");
			TbM.add_to_cart();
			
		}
		else
		{
			Assert.assertFalse(true);
			System.out.println("product not available");

		}
		
		if(TbM.confirm_add_cart()==true)
		{
			Assert.assertTrue(true);
			
			System.out.println("Product added into the cart");
		}
		
		else
		{
			Assert.assertFalse(true);

			
		}
		
		
	}
	
	

}
