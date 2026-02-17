package tests;

import base.BaseTest;
import org.junit.Test;
import pages.RegisterPage;
import utils.AuthSteps;

import java.util.Objects;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {

    @Test
    public void successfulRegistrationTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.registerUserViaUI();
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("login"));
    }

    @Test
    public void shouldShowErrorForShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        String email = "test" + System.currentTimeMillis() + "@mail.com";
        registerPage.register("TestUser", email, "123");
        assertTrue(registerPage.getPasswordErrorText().contains("Некорректный пароль"));
    }
}