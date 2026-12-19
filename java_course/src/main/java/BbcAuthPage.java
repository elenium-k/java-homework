import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BbcAuthPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы главной страницы и формы входа
    private final By signInHeaderBtn = By.xpath("//button[contains(., 'Sign In')] | //a[contains(., 'Sign In')]");
    private final By emailInput = By.cssSelector("input[type='email'], input#user-identifier-input");
    private final By passwordInput = By.cssSelector("input[type='password'], input#password-input");
    private final By submitBtn = By.cssSelector("button[type='submit'], button#submit-button");
    private final By accountProfileIcon = By.cssSelector("[data-testid='header-account-button'], #idcta-username");

    // Локаторы регистрации
    private final By registerNowLink = By.xpath("//a[contains(., 'Register now')]");
    private final By age16OrOverBtn = By.xpath("//a[contains(., '16 or over')] | //button[contains(., '16 or over')]");
    private final By dayInput = By.id("day-input");
    private final By monthInput = By.id("month-input");
    private final By yearInput = By.id("year-input");
    private final By passwordErrorMessage = By.cssSelector("#form-message-password, [data-testid='password-error']");

    public BbcAuthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMainPage() {
        driver.get("https://bbc.com");
    }

    public void clickSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInHeaderBtn)).click();
    }

    public void enterEmailAndContinue(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        emailField.clear();
        emailField.sendKeys(email);
        driver.findElement(submitBtn).click();
    }

    public void enterPasswordAndSubmit(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passField.clear();
        passField.sendKeys(password);
        driver.findElement(submitBtn).click();
    }

    public boolean isUserLoggedIn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountProfileIcon)).isDisplayed();
    }

    public void navigateToRegistration(String day, String month, String year, String newEmail) {
        wait.until(ExpectedConditions.elementToBeClickable(registerNowLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(age16OrOverBtn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(dayInput)).sendKeys(day);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        driver.findElement(submitBtn).click();

        enterEmailAndContinue(newEmail);
    }

    public String getPasswordValidationError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorMessage)).getText();
    }
}
