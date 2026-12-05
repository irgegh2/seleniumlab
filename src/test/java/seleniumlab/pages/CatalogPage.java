package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class CatalogPage extends BasePage {
    private static final String URL = "https://www.demoblaze.com/";
    private static final By FIRST_PRODUCT = By.cssSelector("#tbodyid .card-title a");
    private static final By LAPTOPS = By.linkText("Laptops");
    private static final By NEXT_PAGE = By.id("next2");
    private static final By PRODUCT_CARD = By.xpath("./ancestor::div[@class='card-block']");
    private static final By CARD_PRICE = By.tagName("h5");

    public CatalogPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(URL);
    }

    public void selectLaptops() {
        refreshListing(LAPTOPS);
    }

    public void nextPage() {
        refreshListing(NEXT_PAGE);
    }

    public String priceFor(String product) {
        WebElement card = visible(By.linkText(product)).findElement(PRODUCT_CARD);
        return card.findElement(CARD_PRICE).getText();
    }

    public ProductPage openProduct(String product) {
        clickable(By.linkText(product)).click();
        return new ProductPage(driver, wait);
    }

    private void refreshListing(By control) {
        WebElement previousProduct = visible(FIRST_PRODUCT);
        clickable(control).click();
        wait.until(ExpectedConditions.stalenessOf(previousProduct));
    }
}
