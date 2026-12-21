package ru.practicum;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

class BurgerApi {
    private String accessToken;

    @Step("Создать пользователя через API")
    void registerUser(User user) {
        Response response = request().body(user).post("/register");
        checkUser(response, user);
    }

    @Step("Проверить через API, что можно войти с данными нового пользователя")
    void verifyRegistration(User user) {
        checkUser(login(user), user);
    }

    @Step("Удалить пользователя, если регистрация состоялась")
    void deleteUserIfCreated(User user) {
        if (accessToken == null) {
            Response response = login(user);
            if (response.statusCode() == HTTP_UNAUTHORIZED) {
                return;
            }
            checkUser(response, user);
        }
        request()
                .header("Authorization", accessToken)
                .delete("/user")
                .then()
                .statusCode(HTTP_ACCEPTED)
                .body("success", is(true));
    }

    private Response login(User user) {
        return request()
                .body(Map.of("email", user.email, "password", user.password))
                .post("/login");
    }

    private void checkUser(Response response, User user) {
        response.then().statusCode(HTTP_OK);
        accessToken = response.path("accessToken");
        response.then()
                .body("success", is(true))
                .body("user.email", equalTo(user.email));
    }

    private RequestSpecification request() {
        return given().baseUri(UiTest.BASE_URL + "/api/auth").contentType(JSON);
    }
}
