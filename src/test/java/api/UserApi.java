package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.User;

import static io.restassured.RestAssured.given;
import static utils.Constants.BASE_API;

public class UserApi {



    static {
        RestAssured.baseURI = BASE_API;
    }

    // ===== регистрация =====
    public Response createUser(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/register");
    }

    // ===== логин =====
    public Response loginUser(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .post("/auth/login");
    }

    // ===== удаление =====
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .delete("/auth/user");
    }
}