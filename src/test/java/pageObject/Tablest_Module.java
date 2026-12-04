package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Tablest_Module extends basePage {
	
public	Tablest_Module(WebDriver driver)
	{
		super(driver);
	}

 @FindBy (xpath = "//a[text()='Tablets']")
 WebElement tablet_link;

 @FindBy (xpath = "//a[normalize-space()='Samsung Galaxy Tab 10.1']")
 WebElement samsung_Mobile_product;
 
 @FindBy (xpath = "//span[normalize-space()='Add to Cart']")
 WebElement Add_To_Cart_button;
 
 @FindBy (xpath = "//div[@class='alert alert-success alert-dismissible']/child::a[text()='Samsung Galaxy Tab 10.1']")
		 WebElement Confirm_msg_after_product_add;
 
 
 public WebElement Wait_tablet_link1()
 {
	 return tablet_link;
 }
 
 public void tablet_page()
 {
	 tablet_link.click();
 }
 
 public boolean Wait_tablet_link()
 {
	 samsung_Mobile_product.isDisplayed();
	 
	 return true;
 }
 
 public void add_to_cart()
 {
	 Add_To_Cart_button.click();
	 
 }
 
 public boolean confirm_add_cart()
 {
	 Confirm_msg_after_product_add.isDisplayed();
	 return true;
 }
 
 
	

}
