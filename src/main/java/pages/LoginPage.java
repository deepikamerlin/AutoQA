package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");

    By email = By.name("email");
    By password = By.name("password");

    By loginBtn = By.xpath("//button[contains(text(),'Login')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {

        driver.findElement(signupLoginBtn).click();
    }

    public void login(String user, String pass) {

        driver.findElement(email).sendKeys(user);

        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();
    }
}