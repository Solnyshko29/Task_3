package ru.practicum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.openqa.selenium.support.ui.ExpectedConditions.domPropertyToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;

public class ProfilePage extends BasePage {
    private final By emailInput = By.cssSelector("input[name='name']");
    private final By constructorLink = By.cssSelector("header li a[href='/']");
    private final By logo = By.cssSelector("header nav > div > a[href='/']");
    private final By logoutButton = By.xpath("//button[normalize-space()='Выход']");

    ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что открыт профиль текущего пользователя")
    public ProfilePage assertProfile(String email) {
        wait.until(urlContains("/account/profile"));
        wait.until(domPropertyToBe(visible(emailInput), "value", email));
        return this;
    }

    @Step("Нажать «Конструктор» в шапке")
    public MainPage clickConstructor() {
        click(constructorLink);
        return new MainPage(driver);
    }

    @Step("Нажать логотип Stellar Burgers")
    public MainPage clickLogo() {
        click(logo);
        return new MainPage(driver);
    }

    @Step("Нажать «Выход» в профиле")
    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}
