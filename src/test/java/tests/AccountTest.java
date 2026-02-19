package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.AccountPage;
import pages.MainPage;
import utils.AuthSteps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static utils.Constants.BASE_URL;

public class AccountTest extends BaseTest {

    @Test
    @DisplayName("Редирект на страницу авторизации")
    @Description("Без авторизации, клик на кнопку Личный кабинет ведет на страницу авторизации")
    public void openAccountUnauthorizedRedirectToLoginTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();
        assertTrue(mainPage.isLoginPageOpened());
    }

    @Test
    @DisplayName("Открытие страницы аккаунта")
    @Description("С авторизацией, клик на кнопку Личный кабинет ведет на страницу личного кабинета")
    public void openAccountAuthorizedTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        AccountPage accountPage = new AccountPage(driver);
        assertTrue(accountPage.isProfileOpened());
    }

    @Test
    @DisplayName("Успешный выход из аккаунта")
    @Description("Выход из аккаунта по кнопке выход, редирект на страницу авторизации")
    public void logoutSuccessTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        AccountPage accountPage = new AccountPage(driver);
        accountPage.logout();
        assertTrue(mainPage.isLoginPageOpened());
    }

    @Test
    @DisplayName("Переход на страницу конструктора")
    @Description("Переход на страницу конструктора со страницы аккаунта по клику на конструктор")
    public void fromAccountToConstructorTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        new AccountPage(driver).waitProfileOpened();
        mainPage.clickConstructor();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }
}