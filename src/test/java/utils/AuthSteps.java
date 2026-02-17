package utils;

import api.UserApi;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.User;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.RegisterPage;

import static org.junit.Assert.assertEquals;
import static utils.Constants.LOGIN_PATH;
import static utils.Constants.REGISTER_PATH;

public class AuthSteps {

    private final WebDriver driver;
    private final UserApi userApi = new UserApi();
    private String accessToken;
    private User user;

    public AuthSteps(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Создание нового пользователя через API")
    public void createUserFromAPi() {
        user = UserGenerator.generateUser();
        Response response = userApi.createUser(user);
        assertEquals("Ошибка создания пользователя", 200, response.statusCode());
        accessToken = response.jsonPath().getString("accessToken");
    }

    @Step("Создание пользователя через UI")
    public void registerUserViaUI() {
        String email = UserGenerator.generateEmail();
        String password = UserGenerator.generatePassword();
        String name = UserGenerator.generateName();
        driver.get(REGISTER_PATH);
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, password);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoginPageOpened();
    }

    @Step("Авторизация пользователя через UI")
    public void loginUserUI() {
        driver.get(LOGIN_PATH);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user.getEmail(), user.getPassword());
    }

    @Step("Создание пользователя и вход в систему")
    public void createAndLoginUser() {
        createUserFromAPi();
        loginUserUI();
    }

    @Step("Удаление пользователя через API")
    public void deleteUser() {
        if (accessToken != null) {
            userApi.deleteUser(accessToken);
        }
    }

    @Step("Получение email пользователя")
    public String getEmail() {
        return user.getEmail();
    }

    @Step("Получение пароля пользователя")
    public String getPassword() {
        return user.getPassword();
    }
}