package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ConstantData.ConstantsDataPath;

public class ExtentReportManager {
    private static ExtentReports extent;
    public static ExtentReports getReportInstance() {
    	if (extent == null) {
            //String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(ConstantsDataPath.EXTENTREPORTPATH);
            reporter.config().setDocumentTitle("Automation Test Report");
            reporter.config().setReportName("Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Sourabh Jain");
            extent.setSystemInfo("Environment", "QA");
        }
        return extent;
}
}