package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myaccount extends BasePage {
	
	// constructor

	public Myaccount(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
// locators
	
 @FindBy(xpath="//h2[text()='My Account']") WebElement myaccount;
 
 @FindBy(xpath="//a[text()='Logout']") WebElement logout;
@FindBy(xpath="//a[text()='Continue']") WebElement conti;

public void clicklogout()
{
	
}


 // action method
 
 public boolean myaccount()
 {
	try {
		
		return (myaccount.isDisplayed());
	}catch(Exception e)
	{
		return false;
		
	}
	 
	 
 }
{
	logout.click();
}

public void continuee()
{
	conti.click();
	
}
}
	
	

