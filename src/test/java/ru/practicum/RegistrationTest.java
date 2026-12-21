package ru.practicum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Регистрация")
class RegistrationTest extends UiTest {
    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Регистрация с паролем из шести символов")
    void registerWithMinimumPassword(String browserName) {
        user = User.unique(6);
        var login = openHome(browserName).clickSignIn();

        login.openRegistration().register(user);

        login.assertOpened();
        api.verifyRegistration(user);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Ошибка при пароле из пяти символов")
    void rejectShortPassword(String browserName) {
        user = User.unique(5);
        var registration = openHome(browserName).clickSignIn().openRegistration();

        registration.register(user);

        registration.assertPasswordError();
    }
}
