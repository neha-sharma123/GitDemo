package neha.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import neha.Resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	
	
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ExtentTest test; 
	@Override
	public void onTestStart(ITestResult result)
	{
		// extent.createTest(result.getTestName());
		test = extent.createTest(result.getMethod().getMethodName());
		// result holds information about the test which is running
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		test.fail(result.getThrowable());
		
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} 
		
		String path = null;
		try {
			path = getScreenshot(result.getMethod().getMethodName(), driver );
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(path, result.getMethod().getMethodName());
		// here we are attaching the screenshot taken by getScreenshot method to out ExtentReports
		
	}
	


	@Override
	public void onFinish(ITestContext context)
	{
		// final method to be executed after entire test cases
		extent.flush();
		// this is very important to publish the report
	}
}
