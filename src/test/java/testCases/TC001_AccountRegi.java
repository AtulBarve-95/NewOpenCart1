package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Registration;


public class TC001_AccountRegi extends BaseClass
{

	@Test(groups= {"sanity", "Master"})
	public void verify_acccountregistration()
	{
		try {
		logger.info(" Starting Testcase TC001_AccountRegi");
		HomePage hp= new HomePage(driver);
		
		
		
		hp.Clickmyaccount();
		logger.info(" clicked on myaccount");
		hp.Clickregister();
		logger.info("clicked onregister ");
		
		Registration regi= new Registration(driver);
		
		logger.info(" providing custer details");
		regi.name(" Atul");
		regi.lname("Barve");
		regi.email( "test@gmail.com");
	    regi.tel("9637235814");
	    regi.pass("Admin@123");
	    regi.con("Admin@123");
		
		regi.check();
		regi.submit();
		
		String meg1=regi.message();
		Assert.assertEquals(meg1,"Your Account Has Been Created!");
		
		}
		
		catch(Exception e)
		{
			
			logger.error(" Test fail");
			
			logger.debug("Debug log");
			
			Assert.fail();
		}
		
		logger.info("Finished");	

	}
		
	
	
	
}
