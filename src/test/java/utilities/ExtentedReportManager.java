package utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.xml.XmlTest;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;


public class ExtentedReportManager implements ITestListener {
	
	
	public ExtentSparkReporter sparkReporter;//UI of the report
	public ExtentReports extent;//Populate common information on the report
	public ExtentTest test;//update Status
	
	String repName;
	
	public void onStart(ITestContext testContext) {
		
		/*SimpleDateFormat df = new SimpleDateFormat("YYYY.MM.DD.HH.mm.ss");
		Date dt=new Date();
		String currentDateTimeStamp=df.format(dt);*/
		
		
		String timeStamp= new SimpleDateFormat("YYYY.MM.DD.HH.mm.ss").format(new Date());
		
		  repName="Test-Report-" + timeStamp + ".html";
		  ExtentSparkReporter sparkReporter = new ExtentSparkReporter(".\\reports\\"+ repName);
		  
		  sparkReporter.config().setReportName("OpenCart Test Report");
		  sparkReporter.config().setDocumentTitle("OpenCart Functional Testing");
		  sparkReporter.config().setTheme(Theme.DARK);
		  
		  extent = new ExtentReports();
		  extent.attachReporter(sparkReporter);
		  
		  extent.setSystemInfo("Tester", "Divyashree");
	      extent.setSystemInfo("Environment", "QA");
	      
	      String browser = testContext.getCurrentXmlTest().getParameter("browser");//read from xml file
	      extent.setSystemInfo("Browser", browser);
	      
	      List<String> includeGroups = testContext.getCurrentXmlTest().getIncludedGroups();
	      if(!includeGroups.isEmpty()) {
	    	  extent.setSystemInfo("Groups",includeGroups.toString());
	      }
	      
	      
	  }
	
	  public void onTestSuccess(ITestResult result) {
		  
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());//to display groups in report
		  test.log(Status.PASS,result.getName()+"  got successfully Executed");
		  
	  }
	  
	  public void onTestSkipped(ITestResult result) {
		  
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());//to display groups in report
		  test.log(Status.SKIP,result.getName()+"got Skipped......!");
		  test.log(Status.INFO,result.getThrowable().getMessage());
		  
	  }
	  
	  public void onTestFailure(ITestResult result) {
		    
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());//to display groups in report
		  test.log(Status.FAIL,result.getName()+"  got Failed");
		  test.log(Status.INFO,result.getThrowable().getMessage());
		  
		  try {
		  String imgPath=new BaseClass().captureScreenShot(result.getName());
		  test.addScreenCaptureFromPath(imgPath);
		  }
		  catch(Exception e1)
		  {
			  e1.printStackTrace();
		  }
		  
		  }
	  
	  public void onFinish(ITestContext context) {
		    extent.flush();
		  }
	
	

}
