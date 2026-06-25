package utils;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener — hooks into test events to log to Extent Report.
 * Registered in testng.xml under <listeners>.
 */
public class ExtentReportListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[LISTENER] Test Suite Started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[LISTENER] Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = BaseTest.extentTest.get();
        if (test != null) {
            test.pass("✅ PASSED: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = BaseTest.extentTest.get();
        if (test != null) {
            test.fail("❌ FAILED: " + result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = BaseTest.extentTest.get();
        if (test != null) {
            test.skip("⚠️ SKIPPED: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[LISTENER] Suite Finished | Passed: "
            + context.getPassedTests().size()
            + " | Failed: " + context.getFailedTests().size()
            + " | Skipped: " + context.getSkippedTests().size());
    }
}
