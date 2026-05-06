package testCases;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Loginpage;

public class TC002_Login extends BaseClass  
{

	@Test (groups="sanity")
 public void verifylogin()
 
 {
		
		try {
		logger.info(" This is the logger");
		
		HomePage home= new HomePage(driver);
		home.Clickmyaccount();
		home.login1();
		
		
	Loginpage lo= new Loginpage(driver);
	
	lo.enteremail("atulbarve95@gmail.com");
	lo.enterpassword("Admin@123");
	lo.clickonlogin();	
		}
		
		catch(Exception e)
		{
			Assert.fail();
			
			
		}
		
		
		
		
	
 }
 	
}
