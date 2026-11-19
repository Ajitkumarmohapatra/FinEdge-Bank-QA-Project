
package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.testng.IExecutionListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.ExtentReportManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener, IExecutionListener {

    private ExtentReports extent;

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // Initialize report before execution
    @Override
    public void onExecutionStart() {

        extent = ExtentReportManager.getReportInstance();

        System.out.println("Mifos Automation Execution Started");
    }

    // Create test entry
    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(
                result.getMethod().getMethodName()
        );

        test.set(extentTest);
    }

    // Test passed
    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test passed successfully.");

        test.remove();
    }

    // Test failed
    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest extentTest = test.get();

        extentTest.fail(result.getThrowable());

        String screenshotPath =
                ScreenshotUtil.captureScreenshot(
                        result.getMethod().getMethodName()
                );

        if (screenshotPath != null) {

            try {

                extentTest.addScreenCaptureFromPath(screenshotPath);

            } catch (Exception e) {

                extentTest.warning(
                        "Screenshot attachment failed: " + e.getMessage()
                );
            }

        } else {

            extentTest.warning("Screenshot could not be captured.");
        }

        test.remove();
    }

    // Test skipped
    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest != null) {

            extentTest.skip(result.getThrowable());

            test.remove();
        }
    }

    // Flush report after execution
    @Override
    public void onExecutionFinish() {

        if (extent != null) {

            extent.flush();

            System.out.println("Extent Report Generated Successfully");
        }
    }
}
