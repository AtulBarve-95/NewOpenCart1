package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends BasePage

{

	// call the constructor
	
	public Loginpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	//locators
	
	@FindBy(xpath="//input[@id='input-email']")WebElement emaill;
	@FindBy(xpath="//input[@id='input-password']")WebElement Passwordl;
	@FindBy(xpath="//input[@type='submit']") WebElement loginbutton;
	
	
	// Action methods
	
	public void enteremail(String e)
	{
		emaill.sendKeys(e);
		
	}
	
	public void enterpassword(String p)
	{
		Passwordl.sendKeys(p);
		
	}
	
	public void clickonlogin()
	{
		
		loginbutton.click();
		
	}
	
	
	
	

}
