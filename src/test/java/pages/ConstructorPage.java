package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

import static utils.Constants.BASE_URL;

public class ConstructorPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

//    === активная вкладка конструктора ===
    private final String activeClass = "tab_tab_type_current";

//    === локатор табов ===
    private By tabByName(String name) {
        return By.xpath("//div[contains(@class,'tab_tab')]//span[text()='" + name + "']/..");
    }

//    === нейминг табов ===
    private final By bunsTab = tabByName("Булки");
    private final By saucesTab = tabByName("Соусы");
    private final By fillingsTab = tabByName("Начинки");

    @Step("Клик по табу {locator}")
    private void click(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @Step("Открытие соусов")
    public void openSauces() {
        click(saucesTab);
        wait.until(ExpectedConditions.attributeContains(saucesTab, "class", activeClass));
    }

    @Step("Открытие начинок")
    public void openFillings() {
        click(fillingsTab);
        wait.until(ExpectedConditions.attributeContains(fillingsTab, "class", activeClass));
    }

    @Step("Открытие булок")
    public void openBuns() {
        click(bunsTab);
        wait.until(ExpectedConditions.attributeContains(bunsTab, "class", activeClass));
    }

    @Step("Ожидание загрузки страницы конструктора")
    public void waitForPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsTab));
    }

    @Step("Проверка активной табы")
    private boolean isTabActive(By tab) {
        return Objects.requireNonNull(driver.findElement(tab)
                        .getDomAttribute("class"))
                .contains(activeClass);
    }

    @Step("Открытие страницы конструктора")
    public void open() {
        driver.get(BASE_URL);
        waitForPageLoaded();
    }

    @Step("Проверка активности табы {saucesTab}")
    public boolean isSaucesActive() { return isTabActive(saucesTab); }
    @Step("Проверка активности табы {fillingsTab}")
    public boolean isFillingsActive() { return isTabActive(fillingsTab); }
    @Step("Проверка активности табы {bunsTab}")
    public boolean isBunsActive() { return isTabActive(bunsTab); }
}