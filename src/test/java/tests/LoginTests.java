package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginTests {
    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://your-app-url.com/login");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginSucceeds() {
        loginPage.login("valid@user.com", "correctPassword123");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void invalidLoginShowsError() {
        loginPage.login("wrong@user.com", "wrongpass");
        Assert.assertEquals(loginPage.getErrorText(), "Invalid credentials");
        // Intentionally can be made to fail (e.g. wrong expected text) to
        // demo the Failure Explainer in Phase 4
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}