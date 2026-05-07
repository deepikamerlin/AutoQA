package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import pages.CartPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class CartTests {

    WebDriver driver;

    CartPage cartPage;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadProperties();

        driver = DriverFactory.initializeDriver();

        driver.get(ConfigReader.getProperty("baseUrl"));

        cartPage = new CartPage(driver);
    }

    @Test
    public void addToCartTest() {

        cartPage.addProductToCart();

        cartPage.openCart();
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}