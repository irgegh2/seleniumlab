package seleniumlab;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import seleniumlab.pages.BrowserDialog;
import seleniumlab.pages.CatalogPage;
import seleniumlab.pages.ProductPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartTest extends BrowserTest {
    private static final String PRODUCT = "MacBook air";
    private static final String PRICE = "$700";

    @Test
    @DisplayName("7. Добавить MacBook air в корзину")
    void addsMacBookAirToCart() {
        CatalogPage catalog = new CatalogPage(driver, wait);
        catalog.open();
        catalog.selectLaptops();
        catalog.nextPage();
        assertEquals(PRICE, catalog.priceFor(PRODUCT));

        ProductPage product = catalog.openProduct(PRODUCT);
        assertEquals(PRODUCT, product.name());
        assertEquals(PRICE, product.price());

        BrowserDialog confirmation = product.addToCart();
        assertEquals("Product added", confirmation.text());
        confirmation.accept();
        product.waitForConfirmationToClose();
    }
}
