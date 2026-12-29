package utils;

import java.io.File;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import base.BaseTest;

// Har test ka result HTML report me likhta hai, aur fail hone par screenshot leta hai
public class TestListener implements ITestListener {

    private final ExtentReports extent = ExtentManager.getExtent();
    private ExtentTest test;
    private ITestResult startedTest;

    @Override
    public void onTestStart(ITestResult result) {
        startedTest = result;
        test = extent.createTest(displayName(result));
        test.assignCategory(result.getTestClass().getRealClass().getSimpleName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());

        // Test class BaseTest se bani hai, to uska driver lekar screenshot lete hain
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) testClass).getDriver();
            if (driver != null) {
                String savedPath = ScreenshotUtil.saveToFile(driver, result.getMethod().getMethodName());
                String base64 = ScreenshotUtil.asBase64(driver);
                test.fail("Failure screenshot" + (savedPath == null ? "" : " (saved: " + savedPath + ")"),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Setup fail hone par test start hi nahi hota, tab naya entry banate hain
        if (startedTest != result) {
            test = extent.createTest(displayName(result));
        }
        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        } else {
            test.skip("Test skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("HTML report: " + new File(ExtentManager.REPORT_PATH).getAbsolutePath());
    }

    // Report me naam: TC ka description, data-driven ho to data bhi
    private String displayName(ITestResult result) {
        String name = result.getMethod().getDescription();
        if (name == null || name.isEmpty()) {
            name = result.getMethod().getMethodName();
        }
        Object[] data = result.getParameters();
        if (data != null && data.length > 0) {
            name = name + " " + Arrays.toString(data);
        }
        return name;
    }
}
