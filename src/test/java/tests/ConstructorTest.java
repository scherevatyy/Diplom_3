package tests;

import base.BaseTest;
import org.junit.Test;
import pages.ConstructorPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    public void switchToSaucesTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openSauces();
        assertTrue(page.isSaucesActive());
    }

    @Test
    public void switchToFillingsTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openFillings();
        assertTrue(page.isFillingsActive());
    }

    @Test
    public void switchToBunsTabTest() {
        ConstructorPage page = new ConstructorPage(driver);
        page.open();
        page.openSauces();
        page.openBuns();
        assertTrue(page.isBunsActive());
    }
}