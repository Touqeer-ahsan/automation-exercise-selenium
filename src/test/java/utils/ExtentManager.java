package utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

// HTML report ka ek hi object poore run me use hota hai
public class ExtentManager {

    public static final String REPORT_PATH = "reports/ExtentReport.html";

    private static ExtentReports extent;

    public static synchronized ExtentReports getExtent() {
        if (extent == null) {
            new File("reports").mkdirs();

            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setDocumentTitle("Automation Exercise - Test Report");
            spark.config().setReportName("Selenium + TestNG Automation Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "automationexercise.com");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Java", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }
}
