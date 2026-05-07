package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {

    By productsBtn =
            By.xpath("//a[contains(text(),'Products')]");

    By addToCartBtn =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    By viewCartBtn =
            By.xpath("//u[contains(text(),'View Cart')]");

    By checkoutBtn =
            By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {

        super(driver);

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));
    }

    public void checkout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(productsBtn)
        ).click();

        WebElement addCart =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(addToCartBtn)
                );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                addCart
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(addCart)
        );

        js.executeScript(
                "arguments[0].click();",
                addCart
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(viewCartBtn)
        ).click();

        WebElement checkout =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(checkoutBtn)
                );

        js.executeScript(
                "arguments[0].click();",
                checkout
        );

        System.out.println("Checkout Successful");
    }
}