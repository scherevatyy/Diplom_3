package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.ConstructorPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход на вкладку соусы")
    @Description("Клик по вкладке соусы, активная вкладка соусы")
    public void switchToSaucesTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openSauces();
        assertTrue(page.isSaucesActive());
    }

    @Test
    @DisplayName("Переход на вкладку начинки")
    @Description("Клик по вкладке начинки, активная вкладка начинки")
    public void switchToFillingsTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openFillings();
        assertTrue(page.isFillingsActive());
    }

    @Test
    @DisplayName("Переход на вкладку булки")
    @Description("Клик по вкладке булки, активная вкладка булки")
    public void switchToBunsTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openSauces();
        page.openBuns();
        assertTrue(page.isBunsActive());
    }
}