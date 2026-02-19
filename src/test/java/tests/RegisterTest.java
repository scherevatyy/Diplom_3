package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.RegisterPage;
import utils.AuthSteps;

import java.util.Objects;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Успешная регистрация с корректными данными")
    public void successfulRegistrationTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.registerUserViaUI();
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("login"));
        auth.deleteUser();
    }

    @Test
    @DisplayName("Безуспешная регистрация")
    @Description("Проверка текста ошибки при введении короткого пароля")
    public void shouldShowErrorForShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        String email = "test" + System.currentTimeMillis() + "@mail.com";
        registerPage.register("TestUser", email, "123");
        assertTrue(registerPage.getPasswordErrorText().contains("Некорректный пароль"));
    }
}