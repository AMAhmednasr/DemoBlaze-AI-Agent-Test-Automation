package drivers;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebDriverFactory {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebDriverFactory.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public WebDriverFactory() {

    }

    private static WebDriver getDriver(String browser) {
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        //      *  3 - liskov Substitution Principle (LSP): Objects of a superclass should be replaceable
        //     with objects of a subclass without affecting the correctness of the program. is that i want to use the same method in different classes
        AbsrtactDriver absrtactDriver = browserType.getDriverFactory();
        return absrtactDriver.createDriver();
    }

    public static WebDriver initDriver(String browser) {
        LOGGER.info("Initializing {} WebDriver", browser);
        try {
            WebDriver driver = ThreadGuard.protect(getDriver(browser));
            driverThreadLocal.set(driver);
            LOGGER.info("{} WebDriver initialized", browser);
            return driverThreadLocal.get();
        } catch (RuntimeException e) {
            LOGGER.error("Failed to initialize {} WebDriver", browser, e);
            throw e;
        }
    }

    public static WebDriver getDriver() {

        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                LOGGER.info("WebDriver terminated");
            } catch (RuntimeException e) {
                LOGGER.error("Failed to terminate WebDriver", e);
                throw e;
            } finally {
                driverThreadLocal.remove();
            }
        } else {
            LOGGER.warn("quitDriver called but no active WebDriver exists");
        }
    }
}