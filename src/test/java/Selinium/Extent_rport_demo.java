package Selinium;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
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

public class Extent_rport_demo implements ITestListener {

	public ExtentSparkReporter sparkreporter;
	public ExtentReports extent;
	public ExtentTest test;
	public String rep_name;
	
	//ITestContext - for getting XML data
	//ITestResult - for getting result data
	
	public void onStart(ITestContext testContext) {
		/*
		SimpleDateFormat sdf= new SimpleDateFormat("dd.MM.yyyy.HH.mm.ss");
		
		Date dt= new Date();
		String currentdate = sdf.format(dt);
		
		
		System.out.println(currentdate);
		
		*/
		String cr_Timestamp=new SimpleDateFormat("HH.mm.ss.dd.MM.YYYY").format(new Date());
		System.out.println(cr_Timestamp);
		
		rep_name="Test-Report"+cr_Timestamp+".html";
		
		 sparkreporter= new ExtentSparkReporter(".\\Reports\\"+rep_name);
		sparkreporter.config().setDocumentTitle("Openkart_AUTOMATION");//document name
		sparkreporter.config().setReportName("basicSanity-testing");//report name 
		sparkreporter.config().setTheme(Theme.STANDARD);
		
		
		
		extent = new ExtentReports();
		extent.attachReporter(sparkreporter);
		extent.setSystemInfo("Application-name", "opencart");
		extent.setSystemInfo("Module","Admin");
		extent.setSystemInfo("user-name",System.getProperty("user.name"));
		
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		
		extent.setSystemInfo("Operating System",os);
		
		String browser= testContext.getCurrentXmlTest().getParameter("browser");
		
		extent.setSystemInfo("Browser",browser);
		
		List <String> grps_ls =testContext.getCurrentXmlTest().getIncludedGroups();
		
		if(!grps_ls.isEmpty()) {
			 extent.setSystemInfo("groups",grps_ls.toString());
		}
		
		
	}
	
	public void onTestSuccess(ITestResult result) {
test= extent.createTest(result.getTestClass().getName());
test.assignCategory(result.getMethod().getGroups());
test.log(Status.PASS,(result.getName())+"test is passed" );

	}
	
	public void onTestFailure(ITestResult result) {
		test=extent.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName() +"Test is failed");
	}
	
	
	public void onFinish(ITestContext testContext) {
		extent.flush();
	String pathofExtenReport= System.getProperty("user.dir")+"\\Reports\\"+ rep_name;
	File extentreport= new File(pathofExtenReport);
	
	try {
		Desktop.getDesktop().browse(extentreport.toURI());
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	}
	
	
	
}
