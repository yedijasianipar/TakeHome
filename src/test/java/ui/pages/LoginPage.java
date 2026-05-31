package ui.pages;

import org.openqa.selenium.By;
import ui.base.BasePage;

public class LoginPage extends BasePage {

    // Constructor otomatis memanggil super() dari BasePage untuk setup driver & wait
    public LoginPage() {
        super();
    }

    // ==========================================
    // LOCATORS
    // ==========================================
    private By signInHeaderLink = By.linkText("Sign in");
    private By usernameField = By.id("login_field");
    private By passwordField = By.id("password");
    private By loginButton = By.name("commit");

    // ==========================================
    // ACTION METHODS
    // ==========================================
    public void clickSignInHeader() {
        // Menggunakan waitForClickable bawaan BasePage
        waitForClickable(signInHeaderLink).click();
    }

    public void loginToGitHub(String username, String password) {
        // Pastikan field bersih dulu sebelum mengetik teks baru
        waitForVisibility(usernameField).clear();
        waitForVisibility(usernameField).sendKeys(username);

        waitForVisibility(passwordField).clear();
        waitForVisibility(passwordField).sendKeys(password);

        waitForClickable(loginButton).click();
    }
}