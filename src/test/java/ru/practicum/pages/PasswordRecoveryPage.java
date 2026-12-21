package ru.practicum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PasswordRecoveryPage extends BasePage {
    private final By loginLink = By.linkText("Войти");

    PasswordRecoveryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать «Войти» на странице восстановления пароля")
    public LoginPage clickLogin() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
