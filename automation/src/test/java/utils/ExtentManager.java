package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String path = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(path);
            
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Dual-Site Automation Test Report");
            spark.config().setReportName("HRM & E-Commerce QA Suite");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "Dual-Site Automation (OrangeHRM & Swag Labs)");
            extent.setSystemInfo("Tester", "xyz");
            extent.setSystemInfo("OS", "Windows 11");
            extent.setSystemInfo("Browser", "Chrome");
        }
        return extent;
    }
}
