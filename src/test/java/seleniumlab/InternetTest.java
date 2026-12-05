package seleniumlab;

import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import seleniumlab.pages.BrowserDialog;
import seleniumlab.pages.DynamicLoadingPage;
import seleniumlab.pages.JavaScriptAlertsPage;
import seleniumlab.pages.LoginPage;
import seleniumlab.pages.NewWindowPage;
import seleniumlab.pages.SecureAreaPage;
import seleniumlab.pages.WindowsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InternetTest extends BrowserTest {
    @Test
    @DisplayName("2. Вход с правильными данными")
    void acceptsValidLogin() {
        LoginPage login = new LoginPage(driver, wait);
        login.open();
        SecureAreaPage secureArea = login.loginAs("tomsmith", "SuperSecretPassword!");

        String message = secureArea.message();
        assertTrue(message.contains("You logged into a secure area!"), message);
        assertTrue(secureArea.hasSuccessMessage());
        assertEquals("Secure Area", secureArea.heading());
    }

    @ParameterizedTest(name = "2. Ошибка входа: {2}")
    @CsvSource({
        "invalid-user, SuperSecretPassword!, Your username is invalid!",
        "tomsmith, wrong-password, Your password is invalid!"
    })
    void rejectsInvalidLogin(String username, String password, String expected) {
        LoginPage login = new LoginPage(driver, wait);
        login.open();
        login.submitCredentials(username, password);

        String message = login.message();
        assertTrue(message.contains(expected), message);
        assertTrue(login.hasErrorMessage());
    }

    @Test
    @DisplayName("3. Новая вкладка и возврат к исходной")
    void opensAndClosesNewTab() {
        WindowsPage windows = new WindowsPage(driver, wait);
        windows.open();
        Set<String> originalTabs = windows.tabHandles();

        NewWindowPage newWindow = windows.openNewWindow();
        assertEquals("New Window", newWindow.heading());

        newWindow.closeAndReturnToOriginal();
        assertEquals(originalTabs, windows.tabHandles());
        assertEquals("Opening a new window", windows.heading());
    }

    @Test
    @DisplayName("4. Alert, Confirm и Prompt")
    void handlesJavaScriptDialogs() {
        JavaScriptAlertsPage dialogs = new JavaScriptAlertsPage(driver, wait);
        dialogs.open();

        BrowserDialog alert = dialogs.openAlert();
        assertEquals("I am a JS Alert", alert.text());
        alert.accept();
        assertEquals("You successfully clicked an alert", dialogs.result());

        BrowserDialog confirm = dialogs.openConfirm();
        assertEquals("I am a JS Confirm", confirm.text());
        confirm.accept();
        assertEquals("You clicked: Ok", dialogs.result());

        String input = "Selenium prompt test";
        BrowserDialog prompt = dialogs.openPrompt();
        assertEquals("I am a JS prompt", prompt.text());
        prompt.enterText(input);
        prompt.accept();
        assertEquals("You entered: " + input, dialogs.result());
    }

    @Test
    @DisplayName("5. Дождаться появления динамического текста")
    void waitsForDynamicText() {
        DynamicLoadingPage loading = new DynamicLoadingPage(driver, wait);
        loading.openSecondExample();

        assertFalse(loading.isResultVisible());
        loading.startLoading();
        assertEquals("Hello World!", loading.waitForResult());
    }
}
