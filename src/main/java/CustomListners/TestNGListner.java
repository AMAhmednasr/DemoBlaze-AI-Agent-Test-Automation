package CustomListners;

import drivers.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.testng.IExecutionListener;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.AllureUtils;
import utils.PropertyReader;
import utils.ScreenShotsUtils;

public class TestNGListner implements IInvokedMethodListener, ITestListener, IExecutionListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(TestNGListner.class);

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            MDC.put("testMethod", method.getTestMethod().getMethodName());
            LOGGER.info("Test started: {}", method.getTestMethod().getMethodName());
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            WebDriver driver = WebDriverFactory.getDriver();
            if (driver != null) {
                ScreenShotsUtils.takeScreenshot(driver, testResult.getName());
            } else {
                LOGGER.warn("Screenshot skipped because no active WebDriver exists for {}", testResult.getName());
            }
            LOGGER.info("Test finished: {}", method.getTestMethod().getMethodName());
            MDC.remove("testMethod");
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("Test passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("Test failed: {}", result.getMethod().getMethodName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warn("Test skipped: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onExecutionStart() {
        LOGGER.info("Test execution started");
        PropertyReader.loadProperties();
        AllureUtils.cleanAllureResults();
    }

    @Override
    public void onExecutionFinish() {
        LOGGER.info("Test execution finished");
        AllureUtils.setAllureEnvironment();
        MDC.clear();
    }
}
