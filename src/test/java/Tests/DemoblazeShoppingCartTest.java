package Tests;

import Pages.DemoblazeCartPage;
import Pages.DemoblazeHomePage;
import Pages.DemoblazeProductPage;
import TestData.DemoblazeTestData;
import TestData.DemoblazeTestDataReader;
import bots.ActionsBots;
import bots.WaitBot;
import drivers.WebDriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DemoblazeShoppingCartTest {

    private WebDriver driver;
    private DemoblazeTestData data;
    private ActionsBots actionsBots;
    private WaitBot waitBot;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        data = DemoblazeTestDataReader.getData();
        driver = WebDriverFactory.initDriver("chrome");
        actionsBots = new ActionsBots(driver);
        waitBot = new WaitBot(driver);
        driver.get(data.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }

    private DemoblazeHomePage home() {
        DemoblazeHomePage home = new DemoblazeHomePage(driver);
        home.verifyListingLoaded();
        return home;
    }

    private void acceptProductAddedAlert() {
        actionsBots.acceptAlert();
    }

    private void assertProductAddedAlert() {
        Alert alert = waitBot.untilWithContext("Product added alert", "browser alert",
                currentDriver -> ExpectedConditions.alertIsPresent().apply(currentDriver));
        Assert.assertEquals(alert.getText(), "Product added");
        alert.accept();
    }

    @Test(description = "TC-001: Open and verify product listing")
    public void tc001OpenAndVerifyProductListing() {
        DemoblazeHomePage home = home();
        Assert.assertFalse(driver.findElements(By.cssSelector("#tbodyid .hrefch")).isEmpty());
        Assert.assertEquals(driver.getTitle(), "STORE");
        home.verifyListingLoaded();
    }

    @Test(description = "TC-002: Locate Nokia lumia 1520 in listing")
    public void tc002LocateNokiaLumina1520InListing() {
        DemoblazeHomePage home = home();
        Assert.assertTrue(home.hasVisibleProduct(data.nokiaLumina1520()));
        DemoblazeProductPage product = home.openProduct(data.nokiaLumina1520());
        Assert.assertEquals(product.getName(), data.nokiaLumina1520());
    }

    @Test(description = "TC-003: Filter products by category")
    public void tc003CategoryFiltering() {
        DemoblazeHomePage home = home().selectPhones();
        waitBot.customCondition("Phones category list", currentDriver ->
                home.hasVisibleProduct(data.nokiaLumina1520()) ? Boolean.TRUE : null);
        Assert.assertTrue(home.hasVisibleProduct(data.nokiaLumina1520()));

        home.selectLaptops();
        waitBot.customCondition("Laptops category list", currentDriver ->
                currentDriver.findElements(By.cssSelector("#tbodyid .hrefch")).isEmpty() ? null : Boolean.TRUE);
        Assert.assertFalse(home.hasVisibleProduct(data.nokiaLumina1520()));

        home.selectMonitors();
        waitBot.customCondition("Monitors category list", currentDriver ->
                currentDriver.findElements(By.cssSelector("#tbodyid .hrefch")).isEmpty() ? null : Boolean.TRUE);
        Assert.assertFalse(home.hasVisibleProduct(data.nokiaLumina1520()));
    }

    @Test(description = "TC-004: Search control availability")
    public void tc004ProductSearch() {
        Assert.assertFalse(home().hasSearchControl(),
                "Demoblaze does not provide a confirmed product search control");
    }

    @Test(description = "TC-005: Open Nokia lumia 1520 details")
    public void tc005OpenNokiaLumina1520Details() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        Assert.assertEquals(product.getName(), data.nokiaLumina1520());
        Assert.assertTrue(product.getPrice().startsWith("$"));
        Assert.assertFalse(product.getDescription().isBlank());
        Assert.assertTrue(product.hasAddToCart());
    }

    @Test(description = "TC-006: Verify Nokia configuration controls")
    public void tc006ProductConfigurationOptions() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        Assert.assertTrue(driver.findElements(By.cssSelector("input[type='number'], select[name*='quantity'], [data-test*='quantity']")).isEmpty(),
                "No confirmed Nokia lumia 1520 quantity or variant controls are available on the product detail page");
    }

    @Test(description = "TC-007: Add Nokia lumia 1520 to cart")
    public void tc007AddNokiaLumina1520ToCartEndToEnd() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();
        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 1);
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));
    }

    @Test(description = "TC-008: Add duplicate Nokia lumia 1520")
    public void tc008AddDuplicateNokiaLumina1520() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();

        home().openProduct(data.nokiaLumina1520()).addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = home().openCart();
        Assert.assertEquals(cart.getRowCount(), 2);
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520(), data.nokiaLumina1520()));
        Assert.assertEquals(cart.getTotal(), data.nokiaPrice() * 2);
    }

    @Test(description = "TC-009: Add multiple distinct products")
    public void tc009AddMultipleDistinctProducts() {
        DemoblazeProductPage nokia = home().openProduct(data.nokiaLumina1520());
        nokia.addToCart();
        assertProductAddedAlert();

        DemoblazeProductPage samsung = home().openProduct(data.samsungGalaxyS6());
        samsung.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = samsung.openCart();
        Assert.assertTrue(cart.getItemNames().contains(data.nokiaLumina1520()));
        Assert.assertTrue(cart.getItemNames().contains(data.samsungGalaxyS6()));
        Assert.assertEquals(cart.getTotal(), data.nokiaPrice() + data.samsungPrice());
    }

    @Test(description = "TC-010: Quantity control availability")
    public void tc010ModifyCartQuantity() {
        throw new SkipException("Demoblaze cart does not provide a confirmed quantity control");
    }

    @Test(description = "TC-011: Quantity boundary values")
    public void tc011QuantityBoundaryValues() {
        throw new SkipException("Quantity limits and a quantity input are not confirmed on Demoblaze");
    }

    @Test(description = "TC-012: Remove Nokia lumia 1520")
    public void tc012RemoveNokiaLumina1520() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 1);
        cart.removeFirstItemNamed(data.nokiaLumina1520());
        Assert.assertEquals(cart.getRowCount(), 0);
        Assert.assertEquals(cart.getTotal(), 0);
    }

    @Test(description = "TC-013: Verify cart price display")
    public void tc013VerifyCartPriceDisplay() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        String detailPrice = product.getPrice();
        product.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = product.openCart();
        Assert.assertTrue(detailPrice.contains(String.valueOf(data.nokiaPrice())));
        Assert.assertEquals(cart.getItemPrices(), List.of(data.nokiaPrice()));
    }

    @Test(description = "TC-014: Verify subtotal calculation")
    public void tc014VerifySubtotalCalculation() {
        DemoblazeProductPage nokia = home().openProduct(data.nokiaLumina1520());
        nokia.addToCart();
        assertProductAddedAlert();

        DemoblazeProductPage samsung = home().openProduct(data.samsungGalaxyS6());
        samsung.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = samsung.openCart();
        Assert.assertEquals(cart.getTotal(), data.nokiaPrice() + data.samsungPrice());

        cart.removeFirstItemNamed(data.nokiaLumina1520());
        Assert.assertEquals(cart.getTotal(), data.samsungPrice());
    }

    @Test(description = "TC-015: Cart persistence after navigation")
    public void tc015CartPersistenceAfterNavigation() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();

        DemoblazeHomePage home = home().openHome();
        DemoblazeCartPage cart = home.openCart();
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));

        home().openProduct(data.samsungGalaxyS6());
        cart = home().openCart();
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));
    }

    @Test(description = "TC-016: Cart persistence after reload")
    public void tc016CartPersistenceAfterReload() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();
        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));

        driver.navigate().refresh();
        waitBot.visible(By.cssSelector("#tbodyid"));
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));

        throw new SkipException("Browser-restart persistence requires a separate browser profile and is not confirmed");
    }

    @Test(description = "TC-017: Complete guest add-to-cart workflow")
    public void tc017GuestCartWorkflow() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();
        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));
    }

    @Test(description = "TC-018: Login and logout cart behavior")
    public void tc018LoginAndLogoutCartBehavior() {
        throw new SkipException("Approved valid account credentials and confirmed guest/login cart merge behavior are unavailable");
    }

    @Test(description = "TC-019: Repeated alert handling")
    public void tc019RepeatedAddToCartAlertHandling() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 1);

        product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();
        cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 2);
    }

    @Test(description = "TC-020: Stale or unavailable product action")
    public void tc020StaleProductAction() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        driver.navigate().back();
        waitBot.visible(By.id("tbodyid"));
        driver.navigate().forward();
        waitBot.visible(By.cssSelector(".name"));

        product = new DemoblazeProductPage(driver);
        product.addToCart();
        assertProductAddedAlert();
        Assert.assertEquals(product.openCart().getItemNames(), List.of(data.nokiaLumina1520()));
    }

    @Test(description = "TC-021: Empty and one-item cart boundaries")
    public void tc021CartBoundaryItemCount() {
        DemoblazeCartPage cart = home().openCart();
        Assert.assertEquals(cart.getRowCount(), 0);

        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();
        cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 1);
        Assert.assertEquals(cart.getItemNames(), List.of(data.nokiaLumina1520()));
    }

    @Test(description = "TC-022: Invalid quantity equivalence classes")
    public void tc022InvalidQuantityEquivalenceClasses() {
        throw new SkipException("Demoblaze does not expose a confirmed quantity input or quantity limits");
    }

    @Test(description = "TC-023: Add to cart during network interruption")
    public void tc023NetworkInterruption() {
        throw new SkipException("Network interruption is not controllable in the existing Java Selenium setup without prohibited CDP usage");
    }

    @Test(description = "TC-024: Confirmation alert handling")
    public void tc024SlowOrMissingConfirmationAlert() {
        DemoblazeProductPage product = home().openProduct(data.nokiaLumina1520());
        product.addToCart();
        assertProductAddedAlert();

        DemoblazeCartPage cart = product.openCart();
        Assert.assertEquals(cart.getRowCount(), 1);
    }
}
