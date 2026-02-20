package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

import static utils.Constants.PROFILE_PATH;

public class AccountPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By logoutButton = By.xpath("//button[text()='Выход']");

    @Step("Ожидание открытия профиля")
    public void waitProfileOpened() {
        wait.until(ExpectedConditions.urlContains(PROFILE_PATH));
    }


    @Step("Проверка открытия страницы профиля")
    public boolean isProfileOpened() {
        waitProfileOpened();
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("account/profile");
    }

    @Step("Выход из профиля")
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        wait.until(ExpectedConditions.urlContains("login"));
    }
}