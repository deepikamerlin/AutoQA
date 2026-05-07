package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import pages.ProductPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class ProductTests {

    WebDriver driver;

    ProductPage productPage;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadProperties();

        driver = DriverFactory.initializeDriver();

        driver.get(ConfigReader.getProperty("baseUrl"));

        productPage = new ProductPage(driver);
    }

    @Test
    public void searchProductTest() {

        productPage.searchProduct("Tshirt");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}