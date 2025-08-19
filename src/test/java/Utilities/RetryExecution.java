package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.Reporter;

public class RetryExecution implements IRetryAnalyzer{
	
	int retrylimit = 3;
	int count = 0;
	public boolean retry(ITestResult result) {
		if (count<retrylimit) {
			count++;
			System.out.println("Inside Retry Count="+count);
			Reporter.log("Executing RetryAnalyzer");
			return true;
		}
		
		return false;
	}
}
