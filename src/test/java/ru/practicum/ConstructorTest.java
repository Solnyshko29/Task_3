package ru.practicum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Разделы конструктора")
class ConstructorTest extends UiTest {
    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Возврат к булкам из соусов")
    void switchBackToBuns(String browserName) {
        var main = openHome(browserName);
        main.selectSection("Соусы").assertSectionSelected("Соусы");
        main.selectSection("Булки").assertSectionSelected("Булки");
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Переход к соусам")
    void openSauces(String browserName) {
        openHome(browserName).selectSection("Соусы").assertSectionSelected("Соусы");
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("browsers")
    @DisplayName("Переход к начинкам")
    void openFillings(String browserName) {
        openHome(browserName).selectSection("Начинки").assertSectionSelected("Начинки");
    }
}
