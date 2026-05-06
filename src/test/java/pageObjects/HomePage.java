package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage 
{

	// Constructor
	public  HomePage(WebDriver driver)
	{
		
		super(driver);
		
	}
	
	//locators
	
	//private By myaccount= By.xpath("//span[text()='My Account']");
	
	@FindBy(xpath="//span[text()='My Account']") WebElement myaccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement register;
	
	 @FindBy(linkText ="Login") WebElement login;
	
//Action method
	public void Clickmyaccount()
	{
		
		myaccount.click();
		
	}
	
	
	public void Clickregister()
	{
		
		register.click();
		
	}
	
	
	public void login1()
	{
		
		login.click();
	}
	
}
