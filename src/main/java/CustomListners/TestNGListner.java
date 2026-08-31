package CustomListners;

import drivers.WebDriverFactory;
import org.testng.*;
import utils.AllureUtils;
import utils.PropertyReader;
import utils.ScreenShotsUtils;


public class TestNGListner implements IInvokedMethodListener, ITestListener, IExecutionListener {

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod())
            System.out.println(method.getTestMethod().getMethodName() + " Started");
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            ScreenShotsUtils.takeScreenshot(WebDriverFactory.getDriver(), testResult.getName());
            System.out.println(method.getTestMethod().getMethodName() + " Finished");
        }
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " Passed");
    }


    public void onTestFailure(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " failed");
    }

    public void onTestSkipped(ITestResult result) {
        System.out.println(result.getMethod().getMethodName() + " skipped");
    }

    public void onExecutionStart() {
        System.out.println("Excution stated");
        PropertyReader.loadProperties();
        AllureUtils.cleanAllureResults();
    }

    /**
     * Invoked once all the suites have been run.
     */
    public void onExecutionFinish() {
        System.out.println("Excution Finished  ");
        AllureUtils.setAllureEnvironment();
    }


}
