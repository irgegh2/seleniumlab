package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class ProductPage extends BasePage {
    private static final By NAME = By.cssSelector("#tbodyid .name");
    private static final By PRICE = By.cssSelector("#tbodyid .price-container");
    private static final By ADD_TO_CART = By.linkText("Add to cart");

    ProductPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String name() {
        return visible(NAME).getText();
    }

    public String price() {
        return visible(PRICE).getText().strip().split("\\s+", 2)[0];
    }

    public BrowserDialog addToCart() {
        clickable(ADD_TO_CART).click();
        return waitForDialog();
    }

    public void waitForConfirmationToClose() {
        wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
    }
}
