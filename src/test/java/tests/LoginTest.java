package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;
import utils.AuthSteps;


import static org.junit.Assert.assertEquals;
import static utils.Constants.BASE_URL;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Логин с главной страницы")
    @Description("Полная авторизация с переходом по кнопке койти в аккаунт на главной")
    public void loginFromMainPageTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.createUserFromAPi();
        MainPage mainpage = new MainPage(driver);
        mainpage.clickLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(auth.getEmail(), auth.getPassword());
        mainpage.waitForOrderButton();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Логин с хидера")
    @Description("Полная авторизация с переходом по кнопке личный кабинет в хидере")
    public void loginFromPersonalAccountTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.createUserFromAPi();
        MainPage mainpage = new MainPage(driver);
        mainpage.clickPersonalAccount();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(auth.getEmail(), auth.getPassword());
        mainpage.waitForOrderButton();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Логин со страницы регистрации")
    @Description("Полная авторизация с переходом по кнопке войти на странице регистрации")
    public void loginFromRegisterPageTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.createUserFromAPi();
        MainPage mainpage = new MainPage(driver);
        mainpage.clickLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegister();
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();
        loginPage.login(auth.getEmail(), auth.getPassword());
        mainpage.waitForOrderButton();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Логин со страницы восстановление пароля")
    @Description("Полная авторизация с переходом по кнопке войти на странице восстановления пароля")
    public void loginFromForgotPasswordPageTest() {
        AuthSteps auth = new AuthSteps(driver);
        auth.createUserFromAPi();
        MainPage mainpage = new MainPage(driver);
        mainpage.clickLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPassword();
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();
        loginPage.login(auth.getEmail(), auth.getPassword());
        mainpage.waitForOrderButton();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }


}