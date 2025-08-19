package Listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;

import ConstantData.ConstantsDataPath;
import Utilities.DriverInitialization;
import Utilities.ExtentReportManager;

public class TestListeners extends DriverInitialization implements ITestListener{
	
	ExtentReports extent = ExtentReportManager.getReportInstance();
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test Passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL, "Test Failed");
		// Take screenshot
        //WebDriver is a general interface.So to access screenshot functionality, we must explicitly cast the WebDriver instance to TakesScreenshot.
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		// Ensure SCREENSHOT_PATH is either a File object or converted to one
		File destFile = new File(ConstantsDataPath.SCREENSHOT_PATH);
		try {
			FileUtils.copyFile(srcFile, destFile);
		} 
		catch (IOException e) 
		{
		}

		System.out.println("Screenshot saved at: " + destFile.getAbsolutePath());


	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Test Skipped");

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {

	}

	@Override
	public void onFinish(ITestContext context) {
        extent.flush(); // VERY IMPORTANT - writes report to disk

	}

}
