package ru.practicum;

import io.qameta.allure.Step;

import java.util.UUID;

public class User {
    public final String email;
    public final String password;
    public final String name = "Test User";

    private User(int passwordLength) {
        email = UUID.randomUUID() + "@example.com";
        password = UUID.randomUUID().toString().substring(0, passwordLength);
    }

    @Step("Подготовить уникальный email и пароль длиной {passwordLength} символов")
    static User unique(int passwordLength) {
        return new User(passwordLength);
    }

    @Override
    public String toString() {
        return email;
    }
}
