package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Search_Functionality;
import pageObject.loginForAllCase;
import testBase.BaseClass2;
import testBase.BaseClassPractice;

public class SearchFunctionality extends BaseClassPractice {
	
	@Test (priority=1, groups={"sanity"})
	void search_iMac_Product()
	{
		Search_Functionality S = new Search_Functionality(driver);
		
		S.AddProductName("iMac");
		S.clickSearchButton();
		
		Assert.assertEquals(true, S.iMac_product_display());
		
	}
	
	@Test(priority=2, groups= {"master", "Regression"})
	void search_invalid_product()
	{
		Search_Functionality S = new Search_Functionality(driver);
		driver.navigate().back();
		S.clear_search();

		S.AddProductName("FitBit");
		S.clickSearchButton();
		
		Assert.assertEquals(true, S.Verifymessage_invalidProduct());


		
	}
	
	@Test(priority=3, groups= {"master", "Regression"})
	void TC_SF_003()
	{
		Search_Functionality S = new Search_Functionality(driver);
		S.clear_search();
		S.clickSearchButton();
		Assert.assertEquals(true, S.Verifymessage_invalidProduct());

		
	}
	
	@Test(priority=4, groups={"master", "Regression"})
	void TC_SF_004()

	{
		loginForAllCase lgn = new loginForAllCase(driver);

		lgn.ClickMyAcc();
		lgn.ClickOpenLogin();
		lgn.AddEmailAddress("shelakesushant11@gmail.com");
		lgn.Addpassword("Sushant@0808");
		lgn.clickloginbutton();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(lgn.getLogoutButton()));
		
		Search_Functionality S = new Search_Functionality(driver);
		S.AddProductName("iMac");
		S.clickSearchButton();
		S.iMac_product_display();

		
	}


}
