package drivers;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class WebDriverFactory {

    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private static WebDriver getDriver(String browser) {
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        //      *  3 - liskov Substitution Principle (LSP): Objects of a superclass should be replaceable
        //     with objects of a subclass without affecting the correctness of the program. is that i want to use the same method in different classes
        AbsrtactDriver absrtactDriver = browserType.getDriverFactory();
        return absrtactDriver.createDriver();
    }

    public static WebDriver initDriver(String browser) {

        WebDriver driver = ThreadGuard.protect(getDriver(browser));
        driverThreadLocal.set(driver);
        return driverThreadLocal.get();
    }

    public static WebDriver getDriver() {

        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
        }
    }
}