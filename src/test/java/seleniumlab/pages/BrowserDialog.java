package seleniumlab.pages;

import org.openqa.selenium.Alert;

public final class BrowserDialog {
    private final Alert alert;

    BrowserDialog(Alert alert) {
        this.alert = alert;
    }

    public String text() {
        return alert.getText();
    }

    public void enterText(String input) {
        alert.sendKeys(input);
    }

    public void accept() {
        alert.accept();
    }
}
