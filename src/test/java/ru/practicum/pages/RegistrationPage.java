package ru.practicum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.practicum.User;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationPage extends BasePage {
    private final By nameInput = By.xpath("//label[normalize-space()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following-sibling::input");
    private final By passwordInput = By.cssSelector("form input[type='password']");
    private final By submitButton = By.cssSelector("form button");
    private final By passwordError = By.cssSelector("fieldset .input__error");
    private final By loginLink = By.linkText("Войти");

    RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить форму регистрации и нажать «Зарегистрироваться»")
    public void register(User user) {
        visible(nameInput).sendKeys(user.name);
        visible(emailInput).sendKeys(user.email);
        visible(passwordInput).sendKeys(user.password);
        click(submitButton);
    }

    @Step("Проверить сообщение об ошибке под полем пароля")
    public void assertPasswordError() {
        assertEquals("Некорректный пароль", visible(passwordError).getText());
    }

    @Step("Нажать «Войти» на странице регистрации")
    public LoginPage clickLogin() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
