package utils;

import com.google.common.collect.ImmutableMap;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Path;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;
import static java.nio.file.Files.newInputStream;

public class AllureUtils {

    // Method to clean Allure results folder

    public static void cleanAllureResults() {
        FileUtils.deleteQuietly(new File("test-output/allure-results/"));
    }

    public static void attachScreenshotsToAllure(String screenName, String screenPath) {


        try {
            Allure.addAttachment(screenName, newInputStream(Path.of(screenPath)));
        } catch (Exception e) {
            System.out.println("Failed to attach screenshot to Allure report: " + e.getMessage());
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
