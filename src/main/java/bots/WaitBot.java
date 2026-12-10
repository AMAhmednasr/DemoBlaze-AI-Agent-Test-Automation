package bots;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WaitBot {

    private static final Logger LOGGER = LoggerFactory.getLogger(WaitBot.class);
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration POLLING_INTERVAL = Duration.ofMillis(100);

    private final WebDriver driver;

    public WaitBot(WebDriver driver) {
        this.driver = driver;
    }

    public FluentWait<WebDriver> fluentWait() {
        LOGGER.debug("Creating FluentWait with timeout {} and polling interval {}", DEFAULT_TIMEOUT, POLLING_INTERVAL);
        return new FluentWait<>(driver)
                .withTimeout(DEFAULT_TIMEOUT)
                .pollingEvery(POLLING_INTERVAL)
                .ignoreAll(List.of(
                        StaleElementReferenceException.class,
                        ElementNotInteractableException.class
                ));
    }

    public WebDriverWait webDriverWait() {
        LOGGER.debug("Creating WebDriverWait with timeout {} and polling interval {}", DEFAULT_TIMEOUT, POLLING_INTERVAL);
        return new WebDriverWait(driver, DEFAULT_TIMEOUT, POLLING_INTERVAL);
    }

    public WebElement visible(By locator) {
        return untilWithContext("visibility", locator.toString(),
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement clickable(By locator) {
        return untilWithContext("clickability", locator.toString(),
                ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement present(By locator) {
        return untilWithContext("presence", locator.toString(),
                ExpectedConditions.presenceOfElementLocated(locator));
    }

    public Boolean invisible(By locator) {
        return untilWithContext("invisibility", locator.toString(),
                ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public Boolean urlContains(String value) {
        return untilWithContext("URL contains", value,
                ExpectedConditions.urlContains(value));
    }

    public Boolean textPresent(By locator, String text) {
        return untilWithContext("text presence", locator + " text=" + text,
                ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public <T> T customCondition(String description, Function<WebDriver, T> condition) {
        return untilWithContext(description, description, condition);
    }

    public <T> T untilWithContext(String condition, String context, Function<WebDriver, T> conditionFunction) {
        LOGGER.debug("Waiting for {} ({})", condition, context);
        try {
            T result = webDriverWait().until(conditionFunction);
            LOGGER.debug("Wait condition completed: {} ({})", condition, context);
            return result;
        } catch (TimeoutException e) {
            LOGGER.error("Wait timed out after {} waiting for {} ({})", DEFAULT_TIMEOUT, condition, context, e);
            throw e;
        }
    }
}