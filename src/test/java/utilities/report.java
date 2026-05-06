package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class report implements ITestListener
{
	public ExtentSparkReporter sparkreport; // UI of the report.
	public ExtentReports extent; // populate comman info on the report.
	public ExtentTest test; // Creating test case enties in the report and updat status of the test methods
	
	String repName;
	public void onStart(ITestContext context)  // Execute once when execution is start
	
{
	    
		SimpleDateFormat df= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss"); // date format we can add
		Date dt= new Date();
		
		String currentDatetimestamp=df.format(dt);
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		repName= "Test-Report-" +timeStamp+ ".html";
		
		
		
		sparkreport= new ExtentSparkReporter(".\\Reports\\"+repName);  
		
		sparkreport.config().setDocumentTitle("Opencart Automation report");
		sparkreport.config().setReportName("OpenCart Functional testing");
		sparkreport.config().setTheme(Theme.STANDARD);	
		
		
		
		extent =new ExtentReports();
		extent.attachReporter(sparkreport);
		
		extent.setSystemInfo(" Application"," Opencart");
		extent.setSystemInfo("Environment ", " QA");
		extent.setSystemInfo(" Tester name", " Atul Barve");
		extent.setSystemInfo("Browser name", " Chrome");
		
		String os= context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		String browser= context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		
		List<String> includegGroups= context.getCurrentXmlTest().getIncludedGroups();
		
		if(!includegGroups.isEmpty())
		{
			
			extent.setSystemInfo("Groups", includegGroups.toString());
		}
	
		
	  }
	
	
	
	public void onTestSuccess(ITestResult result) // execute every method is success
	{ 
	    
		test= extent.createTest(result.getClass().getName());// create a new entry in the report.
		test.assignCategory(result.getMethod().getGroups());// to display group in report.
		test.log(Status.PASS, result.getName()+"Got successfully executaed");
		
		 
		 //test.log(Status.PASS, " Test case Passed is:"+result.getName());// update status p/f/s
		
		
	  }
	
	public void onTestFailure(ITestResult result) // execute every method is fail.
	 
	 {
		 
		test=extent.createTest(result.getClass().getName());
		
		
		
		test.log(Status.FAIL," Test case is fail"+result.getName());
		
		test.log(Status.FAIL, "Test case is fail cause is " +result.getThrowable());
		
		
		
		
		
		  }
	 
	public void onTestSkipped(ITestResult result) // execute every method id skipped
	 
	 {
		 
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, " this test case is skip" +result.getName());
		
		
     }

	 
	public void onFinish(ITestContext context) // execute once when text excution is finish.
	 
	 {
		    System.out.println(" This will execute once after finish the test");
     }
	 
	 
	 
	 
		}
	 
	 
	 {

}
