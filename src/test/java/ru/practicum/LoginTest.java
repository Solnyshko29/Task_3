package ru.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Вход в аккаунт")
class LoginTest extends UiTest {
    @BeforeEach
    void createAccount() {
        user = User.unique(12);
        api.registerUser(user);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Вход по кнопке «Войти в аккаунт»")
    void loginFromHome(String browserName) {
        openHome(browserName)
                .clickSignIn()
                .login(user)
                .assertLoggedIn();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Вход через личный кабинет")
    void loginFromAccount(String browserName) {
        openHome(browserName)
                .openAccountAsGuest()
                .login(user)
                .assertLoggedIn();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Вход со страницы регистрации")
    void loginFromRegistration(String browserName) {
        openHome(browserName)
                .clickSignIn()
                .openRegistration()
                .clickLogin()
                .login(user)
                .assertLoggedIn();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Вход со страницы восстановления пароля")
    void loginFromPasswordRecovery(String browserName) {
        openHome(browserName)
                .clickSignIn()
                .openRecovery()
                .clickLogin()
                .login(user)
                .assertLoggedIn();
    }
}
