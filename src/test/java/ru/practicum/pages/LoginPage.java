package ru.practicum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.practicum.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;

public class LoginPage extends BasePage {
    private final By heading = By.tagName("h2");
    private final By emailInput = By.cssSelector("form input[type='text']");
    private final By passwordInput = By.cssSelector("form input[type='password']");
    private final By submitButton = By.cssSelector("form button");
    private final By registrationLink = By.linkText("Зарегистрироваться");
    private final By recoveryLink = By.linkText("Восстановить пароль");

    LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести email и пароль и нажать «Войти»")
    public MainPage login(User user) {
        visible(emailInput).sendKeys(user.email);
        visible(passwordInput).sendKeys(user.password);
        click(submitButton);
        return new MainPage(driver);
    }

    @Step("Открыть форму регистрации")
    public RegistrationPage openRegistration() {
        click(registrationLink);
        return new RegistrationPage(driver);
    }

    @Step("Открыть форму восстановления пароля")
    public PasswordRecoveryPage openRecovery() {
        click(recoveryLink);
        return new PasswordRecoveryPage(driver);
    }

    @Step("Проверить, что открыта форма входа")
    public LoginPage assertOpened() {
        wait.until(urlContains("/login"));
        assertEquals("Вход", visible(heading).getText());
        assertEquals("Войти", visible(submitButton).getText());
        return this;
    }

    @Step("Повторно запросить личный кабинет после выхода")
    public LoginPage reopenAccount() {
        driver.get(visible(MainPage.ACCOUNT_LINK).getDomProperty("href"));
        return this;
    }
}
