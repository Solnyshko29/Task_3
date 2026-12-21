package ru.practicum;

import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.practicum.pages.MainPage;
import ru.practicum.pages.ProfilePage;

@DisplayName("Личный кабинет")
class ProfileTest extends UiTest {
    @BeforeEach
    void createAccount() {
        user = User.unique(12);
        api.registerUser(user);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Переход в личный кабинет по кнопке в шапке")
    void openAccount(String browserName) {
        openLoggedInHome(browserName).openProfile().assertProfile(user.email);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Переход из профиля по ссылке «Конструктор»")
    void returnViaConstructor(String browserName) {
        loggedInProfile(browserName).clickConstructor().assertLoggedIn();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Переход из профиля по логотипу Stellar Burgers")
    void returnViaLogo(String browserName) {
        loggedInProfile(browserName).clickLogo().assertLoggedIn();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("После выхода для доступа к профилю нужен повторный вход")
    void logout(String browserName) {
        loggedInProfile(browserName)
                .logout()
                .assertOpened()
                .reopenAccount()
                .assertOpened();
    }

    @Step("Войти в аккаунт с главной страницы")
    private MainPage openLoggedInHome(String browserName) {
        return openHome(browserName)
                .clickSignIn()
                .login(user)
                .assertLoggedIn();
    }

    @Step("Открыть профиль авторизованного пользователя")
    private ProfilePage loggedInProfile(String browserName) {
        return openLoggedInHome(browserName).openProfile().assertProfile(user.email);
    }
}
