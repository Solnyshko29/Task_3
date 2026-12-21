package ru.practicum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.openqa.selenium.support.ui.ExpectedConditions.attributeContains;

public class MainPage extends BasePage {
    static final By ACCOUNT_LINK = By.cssSelector("header a[href='/account']");

    private final By heading = By.tagName("h1");
    private final By signInButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By orderButton = By.xpath("//button[normalize-space()='Оформить заказ']");
    private final By ingredientImages = By.cssSelector("a[href^='/ingredient/'] img");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать «Войти в аккаунт»")
    public LoginPage clickSignIn() {
        click(signInButton);
        return new LoginPage(driver);
    }

    @Step("Нажать «Личный кабинет» без авторизации")
    public LoginPage openAccountAsGuest() {
        click(ACCOUNT_LINK);
        return new LoginPage(driver);
    }

    @Step("Нажать «Личный кабинет» после входа")
    public ProfilePage openProfile() {
        click(ACCOUNT_LINK);
        return new ProfilePage(driver);
    }

    @Step("Проверить, что открыт конструктор и можно оформить заказ")
    public MainPage assertLoggedIn() {
        assertEquals("Соберите бургер", visible(heading).getText());
        visible(orderButton);
        return this;
    }

    @Step("Переключиться на вкладку «{section}»")
    public MainPage selectSection(String section) {
        // Высота карточек меняется, пока загружаются изображения.
        wait.until(d -> {
            List<WebElement> images = d.findElements(ingredientImages);
            return !images.isEmpty() && images.stream().allMatch(image -> "true".equals(image.getDomProperty("complete")));
        });
        click(tab(section));
        return this;
    }

    @Step("Проверить активную вкладку и прокрутку списка к разделу «{section}»")
    public void assertSectionSelected(String section) {
        WebElement title = visible(By.xpath("//h2[normalize-space()='" + section + "']"));
        WebElement menu = title.findElement(By.xpath(".."));
        wait.until(d -> Math.abs(title.getRect().y - menu.getRect().y) <= 1);
        wait.until(attributeContains(tab(section), "class", "tab_tab_type_current"));
    }

    private By tab(String section) {
        return By.xpath("//div[contains(@class,'tab_tab')][span[normalize-space()='" + section + "']]");
    }
}
