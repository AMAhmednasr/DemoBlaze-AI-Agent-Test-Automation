package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScreenShotsUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenShotsUtils.class);

    public static void takeScreenshot(WebDriver driver, String screenshotName) {

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("test-output/screenshots/" + screenshotName + ".png");
            FileUtils.copyFile(src, dest);
            AllureUtils.attachScreenshotsToAllure(screenshotName, dest.getAbsolutePath());
            LOGGER.info("Screenshot captured: {}", dest.getAbsolutePath());
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot: {}", screenshotName, e);
        }
    }

}
