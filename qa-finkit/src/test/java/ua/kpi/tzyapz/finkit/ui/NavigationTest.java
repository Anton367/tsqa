package ua.kpi.tzyapz.finkit.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Зразок UI-тесту Selenium WebDriver. Має тег "ui" і за замовчуванням не запускається.
 * Запуск: mvn test -DexcludedGroups=none   (потрібен встановлений Chrome; драйвер завантажує Selenium Manager)
 */
@Tag("ui")
@DisplayName("TC-SRS-017: навігація до 4 зазначених розділів успішна")
class NavigationTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1280,900");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    @Test
    @DisplayName("TC-SRS-017: навігація до 4 зазначених розділів успішна")
    void MenuNavigation() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.findElement(By.name("username")).click();
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).click();
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input.button[value='Log In']")).click();
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#showOverview > .title")));
        assertEquals("Accounts Overview", title.getText());
        driver.findElement(By.linkText("Transfer Funds")).click();
        title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#showForm > .title")));
        assertEquals("Transfer Funds", title.getText());
        driver.findElement(By.linkText("Request Loan")).click();
        title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#requestLoanForm > .title")));
        assertEquals("Apply for a Loan", title.getText());
        driver.findElement(By.linkText("Update Contact Info")).click();
        title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#updateProfileForm > .title")));
        assertEquals("Update Profile", title.getText());
    }
}