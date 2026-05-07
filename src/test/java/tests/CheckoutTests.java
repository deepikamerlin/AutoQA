package tests;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.CheckoutPage;

import utils.ConfigReader;
import utils.DriverFactory;

public class CheckoutTests {

    WebDriver driver;

    CheckoutPage checkoutPage;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadProperties();

        driver = DriverFactory.initializeDriver();

        driver.get(
                ConfigReader.getProperty("baseUrl")
        );

        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    public void checkoutTest() throws InterruptedException {

        checkoutPage.checkout();
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}
