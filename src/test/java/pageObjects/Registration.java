package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Registration extends BasePage {
	
	// constructor
	public Registration(WebDriver driver)
	{
		
		super(driver);
		
	}
	
	// locators
	
	@FindBy(xpath="//input[@id=\"input-firstname\"]") WebElement name;
	@FindBy(xpath="//input[@id=\"input-lastname\"]") WebElement lastname;
	
	@FindBy(xpath="//input[@id=\"input-email\"]") WebElement email;
	@FindBy(xpath="//input[@id=\"input-telephone\"]") WebElement tel;
	@FindBy(xpath="//input[@id=\"input-password\"]") WebElement pass;
	@FindBy(xpath="//input[@id=\"input-confirm\"]") WebElement con;
	@FindBy(xpath=" //input[@type=\"checkbox\"]") WebElement check;
	
	@FindBy(xpath="//input[@type=\"submit\"]")WebElement submit;
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']") WebElement confirmation;
	
	
	
	
	
// Action method
	
	public void name(String n)
	{
		
 	name.sendKeys(n);
	}

	public void lname(String ln)
	{
		lastname.sendKeys(ln);
		
	}
	
	public void email(String em)
	{
		
		email.sendKeys(em);
	}
	
	
	
	public void tel(String tell) 
	
	{
		tel.sendKeys(tell);
	}
	
	
	public void pass(String p)
	{
		
		pass.sendKeys(p);
		
	}
	public void con(String c)
	{
		con.sendKeys(c);
		
		
	}
	
	public void check()
	{
		check.click();
		
		
	}
	
	
	public void submit()
	{
		
		submit.click();
		
	}
	
	public String message()
	{
		
	try
	{
			
	return (confirmation.getText());
	}catch(Exception e)
	
	
	{
	return(e.getMessage());	
			
	}

		
	}
		
	}
	
	

