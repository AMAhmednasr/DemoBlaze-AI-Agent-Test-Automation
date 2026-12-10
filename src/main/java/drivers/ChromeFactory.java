package drivers;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChromeFactory extends AbsrtactDriver {

    private static final Logger LOGGER = LoggerFactory.getLogger(ChromeFactory.class);

    private ChromeOptions getOptions() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-popup-infobars");
        options.addArguments("--disable-popup-extensions");
        options.addArguments("--disable-popup-gpu");
        options.addArguments("--start-maximized");

        // Disable Chrome password leak detection
        options.setExperimentalOption(
                "prefs",
                java.util.Map.of(
                        "profile.password_manager_leak_detection", false
                )
        );

        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        return options;
    }

    @Override
    public WebDriver createDriver() {
        LOGGER.debug("Creating ChromeDriver");
        return new ChromeDriver(getOptions());
    }
}