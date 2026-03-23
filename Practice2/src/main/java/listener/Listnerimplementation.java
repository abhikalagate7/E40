package listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class Listnerimplementation implements ITestListener, ISuiteListener {
	
	
	public ExtentReports report;
	public ExtentTest test;
	public void onStart(ISuite suite) {
		
		Date d = new Date();
		String newdate=d.toString().replace(" ", "_").replace(":", "_");
		//below line meaning-: report in the form of html. folder name-:AdvanceReport ith nav dil ki apoap tyar hoto folder. ani reports name-:Reports 
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/Reports_"+newdate+".html");
		spark.config().setDocumentTitle("NinzaCRM");
		spark.config().setReportName("CRMReport");
		spark.config().setTheme(Theme.DARK);
		//below line madhe ExtentReports report = new ExtentReports(); ashi line hoti pn flush method sathi evdh ghetl i.e 'ExtentReports report' la var public kel
		report=new ExtentReports();  
		report.attachReporter(spark);
		report.setSystemInfo("os", "window");
		report.setSystemInfo("windowVersion", "11");
		report.setSystemInfo("browser", "chrome");
	}

	public void onFinish(ISuite suite) {
		report.flush();
		
	}
 
	
	public void onTestStart(ITestResult result) {
		//agogr khalchi line ashi hot OnTestSuccess madhe test ya shabdala errro yet hota so var class name chya khali declare krun ghetla i.e. public ExtentTest test; 
		//ExtentTest test = report.createTest(result.getMethod().getMethodName());  
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "execution got started");  //printing satement ahe
		Reporter.log(result.getMethod().getMethodName()+"Execution started", true);
		
	}

	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "execution completed successfully");   //printing satement ahe
		Reporter.log(result.getMethod().getMethodName()+"Execution Completed successfully", true);
	}

	public void onTestFailure(ITestResult result) {
		String testcase = result.getMethod().getMethodName(); //test case methid ch nav yet report madhe hi line 8.54 5th video madhe lihili.
		test.log(Status.FAIL, "execution failed");   //printing satement ahe
		Reporter.log(result.getMethod().getMethodName()+"Execution Completed successfully", true);
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver; //'driver' shabdh khodun BaseClass i.e class name lihil. ani base class madhe line no79 sdriver.
	    String src = ts.getScreenshotAs(OutputType.BASE64);
	    test.addScreenCaptureFromBase64String(src,testcase+newdate);
	    
		//below sagl Listner chya velela hot pn ata ExtentReport madhe report madhe screnshot disnya sathi Base64 line no 74 la lihil
		//File src = new File("./screenshot/ninzacrm_"+newdate+".png");  //yatl 'screenshot' shabdh mhanje folder name.
		//try {
		//	FileHandler.copy(temp, src);
		//} catch (IOException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		//}  //Filehandler import kartana selenium option madhun ghene.
	}

	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "execution got skipped");   //printing satement ahe
		Reporter.log(result.getMethod().getMethodName()+"Execution Skipped successfully", true);
		
	}
	
	

}
