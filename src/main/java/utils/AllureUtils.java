package utils;

import com.google.common.collect.ImmutableMap;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;
import static java.nio.file.Files.newInputStream;

public class AllureUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(AllureUtils.class);

    // Method to clean Allure results folder

    public static void cleanAllureResults() {
        FileUtils.deleteQuietly(new File("test-output/allure-results/"));
    }

    public static void attachScreenshotsToAllure(String screenName, String screenPath) {


        try {
            Allure.addAttachment(screenName, newInputStream(Path.of(screenPath)));
            LOGGER.info("Screenshot attached to Allure: {}", screenName);
        } catch (Exception e) {
            LOGGER.error("Failed to attach screenshot to Allure report: {}", screenName, e);
        }
    }

    public static void setAllureEnvironment() {

        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", System.getProperty("os.name"))
                        .put("JDK Version", System.getProperty("java.runtime.version"))
                        .put("Test URL", "https://www.saucedemo.com/")
                        .build(), System.getProperty("user.dir") +
                        File.separator + "test-output/allure-results" + File.separator
        );
    }
}
