package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Search_Functionality extends basePage{
	
	public Search_Functionality(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath="//input[@name='search']")
	WebElement SearchInput;
	
	@FindBy (xpath = "//span[@class='input-group-btn']")
	WebElement SearchButton;
	
	@FindBy (xpath = "//a[text()='iMac']")
	WebElement iMac_product;
	
	@FindBy (xpath="//p[text()='There is no product that matches the search criteria.']")
	WebElement message_invalidProduct;
	
	public void AddProductName(String product)
	{
		SearchInput.sendKeys(product);
	}
	
	public void clickSearchButton()
	{
		SearchButton.click();
	}
	
	public boolean iMac_product_display()
	{
		return iMac_product.isDisplayed();
	}
	
	public void clear_search()
	{
		SearchInput.clear();
	}
	
	public boolean Verifymessage_invalidProduct()
	{
		return message_invalidProduct.isDisplayed();
	}

}
