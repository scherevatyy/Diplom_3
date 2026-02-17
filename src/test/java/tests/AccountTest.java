package tests;

import base.BaseTest;
import org.junit.Test;
import pages.AccountPage;
import pages.MainPage;
import utils.AuthSteps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static utils.Constants.BASE_URL;

public class AccountTest extends BaseTest {

    @Test
    public void openAccountUnauthorizedRedirectToLoginTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();
        assertTrue(mainPage.isLoginPageOpened());
    }

    @Test
    public void openAccountAuthorizedTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        AccountPage accountPage = new AccountPage(driver);
        assertTrue(accountPage.isProfileOpened());
    }

    @Test
    public void logoutSuccessTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        AccountPage accountPage = new AccountPage(driver);
        accountPage.logout();
        assertTrue(mainPage.isLoginPageOpened());
    }

    @Test
    public void fromAccountToConstructorTest() {
        new AuthSteps(driver).createAndLoginUser();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPersonalAccount();
        new AccountPage(driver).waitProfileOpened();
        mainPage.clickConstructor();
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }
}