package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginTests {

    WebDriver driver;

    LoginPage loginPage;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadProperties();

        driver = DriverFactory.initializeDriver();

        driver.get(ConfigReader.getProperty("baseUrl"));

        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {

        loginPage.openLoginPage();

        loginPage.login("test@gmail.com",
                "test123");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}