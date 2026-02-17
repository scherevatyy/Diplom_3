package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // кнопка "Войти в аккаунт"
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");

    // переход в личный кабинет
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");

    // кнопка "Конструктор"
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");

    // логотип Stellar Burgers
    private final By logoButton = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");

    // модальный оверлей
    private final By modalOverlay = By.className("Modal_modal_overlay__x2ZCr");


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Переход в личный кабинет")
    public void clickPersonalAccount() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Переход в конструктор")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Ожидание готовности страницы авторизации")
    public boolean isLoginPageOpened() {
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("login");
    }

    @Step("Ожидание готовности главной страницы")
    public void waitUntilPageReady() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
    }

    @Step("Открытие личного кабинета")
    public void openPersonalAccount() {
        waitUntilPageReady();
        clickPersonalAccount();
    }

    @Step("Ожидание готовности кнопки заказов")
    public void waitForOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[text()='Оформить заказ']")
                ));
    }
}