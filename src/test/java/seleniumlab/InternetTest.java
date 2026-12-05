package seleniumlab;

import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InternetTest extends BrowserTest {
    private static final String SITE = "https://the-internet.herokuapp.com";
    private static final By FLASH = By.id("flash");
    private static final By RESULT = By.id("result");

    @Test
    @DisplayName("2. Вход с правильными данными")
    void acceptsValidLogin() {
        submitLogin("tomsmith", "SuperSecretPassword!");

        WebElement message = visible(FLASH);
        assertTrue(message.getText().contains("You logged into a secure area!"), message.getText());
        assertTrue(message.getDomAttribute("class").contains("success"));
        assertEquals("Secure Area", visible(By.cssSelector("#content h2")).getText());
    }

    @ParameterizedTest(name = "2. Ошибка входа: {2}")
    @CsvSource({
        "invalid-user, SuperSecretPassword!, Your username is invalid!",
        "tomsmith, wrong-password, Your password is invalid!"
    })
    void rejectsInvalidLogin(String username, String password, String expected) {
        submitLogin(username, password);

        WebElement message = visible(FLASH);
        assertTrue(message.getText().contains(expected), message.getText());
        assertTrue(message.getDomAttribute("class").contains("error"));
    }

    private void submitLogin(String username, String password) {
        driver.get(SITE + "/login");
        visible(By.id("username")).sendKeys(username);
        visible(By.id("password")).sendKeys(password);
        clickable(By.cssSelector("#login button[type='submit']")).click();
    }

    @Test
    @DisplayName("3. Новая вкладка и возврат к исходной")
    void opensAndClosesNewTab() {
        driver.get(SITE + "/windows");
        String original = driver.getWindowHandle();
        Set<String> tabs = driver.getWindowHandles();

        clickable(By.linkText("Click Here")).click();
        switchToNewTab(tabs);
        assertEquals("New Window", visible(By.tagName("h3")).getText());

        driver.close();
        driver.switchTo().window(original);
        assertEquals(tabs, driver.getWindowHandles());
        assertEquals("Opening a new window", visible(By.cssSelector("#content h3")).getText());
    }

    @Test
    @DisplayName("4. Alert, Confirm и Prompt")
    void handlesJavaScriptDialogs() {
        driver.get(SITE + "/javascript_alerts");

        Alert alert = openDialog("Click for JS Alert");
        assertEquals("I am a JS Alert", alert.getText());
        alert.accept();
        assertEquals("You successfully clicked an alert", visible(RESULT).getText());

        Alert confirm = openDialog("Click for JS Confirm");
        assertEquals("I am a JS Confirm", confirm.getText());
        confirm.accept();
        assertEquals("You clicked: Ok", visible(RESULT).getText());

        String input = "Selenium prompt test";
        Alert prompt = openDialog("Click for JS Prompt");
        assertEquals("I am a JS prompt", prompt.getText());
        prompt.sendKeys(input);
        prompt.accept();
        assertEquals("You entered: " + input, visible(RESULT).getText());
    }

    private Alert openDialog(String buttonText) {
        clickable(By.xpath("//button[normalize-space(.)='" + buttonText + "']")).click();
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    @Test
    @DisplayName("5. Дождаться появления динамического текста")
    void waitsForDynamicText() {
        driver.get(SITE + "/dynamic_loading");
        clickable(By.partialLinkText("Example 2")).click();

        By message = By.cssSelector("#finish h4");
        assertFalse(driver.findElements(message).stream().anyMatch(WebElement::isDisplayed));
        clickable(By.cssSelector("#start button")).click();
        assertEquals("Hello World!", wait.until(ExpectedConditions.visibilityOfElementLocated(message)).getText());
    }
}
