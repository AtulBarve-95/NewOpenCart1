package testCases;

import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v136.filesystem.model.File;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	

	WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"sanity","Regression", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws 
IOException
	{
		
		
		// loading config.properties file.
		
		FileReader file= new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
		
		case "chrome" : driver = new ChromeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		
		default : System.out.println("Invalid user name"); return;
		}
		
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));// this will read value from then 
		driver.manage().window().maximize();
		
		
		
		
	}
	
	
	public String capturescree(String tname)
	{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	
      TakesScreenshot takesScreenshot=(TakesScreenshot)driver;
      
      File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
      
      String targetFilePath=System.getProperty(("user.dir")+"\\screenshots\\"+tname + timeStamp);
      File targetFile = new File(targetFilePath);
      
      sourceFile.renameTo(targetFile);
      
      return targetFilePath;
      
      
      
		
		
		
		
	}
	
	@AfterClass(groups= {"Sanity","Regression", "Master"})
	public void tearDown()
	{
		
		//driver.quit();
		
	}
	

}
