import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import static org.junit.jupiter.api.Assertions.*;

public class BbcAuthTest {
    private WebDriver driver;
    private BbcAuthPage authPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        authPage = new BbcAuthPage(driver);
    }

    @Test
    @DisplayName("TC-001: Успешная авторизация на сайте BBC")
    public void testSuccessfulLogin() {
        authPage.openMainPage();
        authPage.clickSignIn();

        // Подставьте реальные тестовые учетные данные
        authPage.enterEmailAndContinue("valid_test_user@example.com");
        authPage.enterPasswordAndSubmit("ValidPass123!");

        assertTrue(authPage.isUserLoggedIn(), "Иконка профиля должна отображаться после успешного входа");
    }

    @Test
    @DisplayName("TC-002: Негативная проверка валидации короткого пароля при регистрации")
    public void testShortPasswordRegistrationError() {
        authPage.openMainPage();
        authPage.clickSignIn();

        String uniqueEmail = "qa_test_" + System.currentTimeMillis() + "@example.com";
        authPage.navigateToRegistration("15", "05", "1995", uniqueEmail);

        authPage.enterPasswordAndSubmit("abcde");

        String errorText = authPage.getPasswordValidationError();
        assertFalse(errorText.isEmpty(), "Должно отображаться сообщение об ошибке валидации пароля");
        assertTrue(errorText.toLowerCase().contains("short") || errorText.toLowerCase().contains("eight"),
                "Текст ошибки должен указывать на недостаточную длину пароля. Фактический текст: " + errorText);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
