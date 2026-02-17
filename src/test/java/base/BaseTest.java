package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.AuthSteps;

import static utils.Constants.BASE_URL;

public class BaseTest {

    protected WebDriver driver;
    protected AuthSteps authSteps;   // ← важно

    @Before
    @Step("Запуск браузера")
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        if (browser.equalsIgnoreCase("yandex")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");
            driver = new ChromeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        authSteps = new AuthSteps(driver);
    }

    @After
    @Step("Закрытие браузера и удаление тестовых данных")
    public void tearDown() {
        if (authSteps != null) {
            authSteps.deleteUser();
        }
        if (driver != null) {
            driver.quit();
        }
    }
}