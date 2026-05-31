package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import ui.base.BasePage;

public class GistPage extends BasePage {

    // Constructor otomatis memanggil super() dari BasePage untuk setup driver & wait
    public GistPage() {
        super();
    }

    // =========================================================================
    // LOCATORS (Gabungan dari GistHomePage, GistPage Asli, & GistDetailPage)
    // =========================================================================

    // 1. Home Page Component
    private By createGistIcon = By.id("gists-header-new-gist");

    // 2. Form Create / Edit Component
    private By descriptionField = By.name("gist[description]");
    private By filenameField = By.name("gist[contents][][name]");
    private By codeEditor = By.className("CodeMirror");
    private By submitButton = By.cssSelector("button.hx_create-pr-button");
    private By dropdownToggle = By.cssSelector("summary.select-menu-button");
    private By publicGistOption = By.xpath("//span[contains(@class, 'select-menu-item-heading') and contains(text(), 'Create public gist')]");
    private By updateButton = By.xpath("//button[contains(text(), 'Update public gist')]");

    // 3. Detail Page Component
    private By firstGistLink = By.cssSelector("strong.css-truncate-target");
    private By gistFilenameDisplay = By.cssSelector("strong.gist-blob-name");
    private By editButton = By.cssSelector("a.Button--secondary.Button--small.Button");
    private By deleteButton = By.xpath("//button[contains(@class, 'Button--danger')]");


    // =========================================================================
    // ACTION METHODS (Urutan Berdasarkan Alur Flow CRUD)
    // =========================================================================

    // --- ALUR HOME ---
    public boolean isUserLoggedIn() {
        return waitForVisibility(createGistIcon).isDisplayed();
    }

    public void clickCreateNewGist() {
        waitForClickable(createGistIcon).click();
    }

    // --- ALUR CREATE ---
    public void fillGistForm(String description, String filename, String codeText) {
        waitForVisibility(descriptionField).clear();
        waitForVisibility(descriptionField).sendKeys(description);

        waitForVisibility(filenameField).clear();
        waitForVisibility(filenameField).sendKeys(filename);

        waitForClickable(codeEditor).click();
        new Actions(driver).sendKeys(codeText).perform();
    }

    public void submitPublicGist() {
        String currentBtnText = waitForVisibility(submitButton).getText();

        if (currentBtnText.toLowerCase().contains("secret")) {
            waitForClickable(dropdownToggle).click();
            waitForClickable(publicGistOption).click();
        }

        waitForClickable(submitButton).click();
    }

    // --- ALUR READ / DETAIL ---
    public void clickFirstGistFromList() {
        waitForClickable(firstGistLink).click();
    }

    public String getGistFilename() {
        return waitForVisibility(gistFilenameDisplay).getText();
    }

    // --- ALUR UPDATE ---
    public void clickEditGist() {
        WebElement element = waitForVisibility(editButton);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void fillGistFormForEdit(String description, String codeText) {
        waitForVisibility(descriptionField).clear();
        waitForVisibility(descriptionField).sendKeys(description);

        waitForClickable(codeEditor).click();
        new Actions(driver).sendKeys(codeText).perform();
    }

    public void submitEditGist() {
        waitForClickable(updateButton).click();
    }

    // --- ALUR DELETE ---
    public void clickDeleteGist() {
        waitForClickable(deleteButton).click();
        driver.switchTo().alert().accept();
    }
}