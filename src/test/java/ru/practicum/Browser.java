package ru.practicum;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Browser {
    @Step("Запустить браузер {browserName}")
    public WebDriver getWebDriver(String browserName) {
        switch (browserName) {
            case "chrome":
                return new ChromeDriver();
            case "yandex":
                ChromeOptions options = new ChromeOptions();
                options.setBinary(findYandex());
                options.setBrowserVersion("154");
                return new ChromeDriver(options);
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
    }

    private String findYandex() {
        List<String> paths = List.of(
                "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                System.getProperty("user.home") + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe"
        );
        for (String path : paths) {
            if (Files.exists(Paths.get(path))) {
                return path;
            }
        }
        throw new IllegalStateException("Не получилось найти Яндекс Браузер");
    }
}
