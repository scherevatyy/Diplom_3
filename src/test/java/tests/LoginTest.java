package tests;

import base.BaseTest;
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