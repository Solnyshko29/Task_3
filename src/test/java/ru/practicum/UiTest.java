package ru.practicum;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import ru.practicum.pages.MainPage;

import java.util.Locale;

abstract class UiTest {
    static final String BASE_URL = "https://stellarburgers.education-services.ru";
    final BurgerApi api = new BurgerApi();
    User user;
    private WebDriver driver;

    static String[] browsers() {
        String browser = System.getProperty("browser");
        return browser == null ? new String[]{"chrome", "yandex"} : new String[]{browser.toLowerCase(Locale.ROOT)};
    }

    @Step("Открыть Stellar Burgers в браузере {browserName}")
    MainPage openHome(String browserName) {
        driver = new Browser().getWebDriver(browserName);
        driver.get(BASE_URL + "/");
        return new MainPage(driver);
    }

    @AfterEach
    void cleanUpUser() {
        if (user != null) {
            api.deleteUserIfCreated(user);
        }
    }

    @AfterEach
    @Step("Закрыть браузер")
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
