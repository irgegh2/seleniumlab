package seleniumlab;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartTest extends BrowserTest {
    private static final String PRODUCT = "MacBook air";
    private static final String PRICE = "$700";
    private static final By FIRST_PRODUCT = By.cssSelector("#tbodyid .card-title a");

    @Test
    @DisplayName("7. Добавить MacBook air в корзину")
    void addsMacBookAirToCart() {
        driver.get("https://www.demoblaze.com/");

        WebElement firstOnHomePage = visible(FIRST_PRODUCT);
        clickable(By.linkText("Laptops")).click();
        wait.until(ExpectedConditions.stalenessOf(firstOnHomePage));

        WebElement firstOnLaptopsPage = visible(FIRST_PRODUCT);
        clickable(By.id("next2")).click();
        wait.until(ExpectedConditions.stalenessOf(firstOnLaptopsPage));

        By productLink = By.linkText(PRODUCT);
        WebElement card = visible(productLink).findElement(By.xpath("./ancestor::div[@class='card-block']"));
        assertEquals(PRICE, card.findElement(By.tagName("h5")).getText());
        clickable(productLink).click();

        assertEquals(PRODUCT, visible(By.cssSelector("#tbodyid .name")).getText());
        String productPrice = visible(By.cssSelector("#tbodyid .price-container")).getText().strip();
        assertEquals(PRICE, productPrice.split("\\s+", 2)[0]);

        clickable(By.linkText("Add to cart")).click();
        Alert confirmation = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Product added", confirmation.getText());
        confirmation.accept();
        wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
    }
}
