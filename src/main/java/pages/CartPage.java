package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    By addToCartBtn =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    By cartBtn = By.xpath("//a[contains(text(),'Cart')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void addProductToCart() {

        driver.findElement(addToCartBtn).click();
    }

    public void openCart() {

        driver.findElement(cartBtn).click();
    }
}