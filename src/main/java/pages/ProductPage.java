package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    By productsBtn = By.xpath("//a[contains(text(),'Products')]");

    By searchBox = By.id("search_product");

    By searchBtn = By.id("submit_search");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String product) {

        driver.findElement(productsBtn).click();

        driver.findElement(searchBox).sendKeys(product);

        driver.findElement(searchBtn).click();
    }
}
