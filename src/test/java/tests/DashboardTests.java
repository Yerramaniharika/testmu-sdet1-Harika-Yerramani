package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.DashboardPage;
import java.util.List;

public class DashboardTests {
    WebDriver driver;
    DashboardPage dashboardPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        // Using a public demo site as a placeholder target — swap for your
        // real dashboard URL once available
        driver.get("https://the-internet.herokuapp.com/");
        dashboardPage = new DashboardPage(driver);
    }

    @Test
    public void widgetsLoadOnDashboard() {
        // Demo assertion against page title as a stand-in for widget presence
        Assert.assertTrue(driver.getTitle().contains("Internet"));
    }

    @Test
    public void dashboardTitleMatchesExpected_INTENTIONAL_FAIL() {
        // Intentionally wrong expected value — this is the test we WANT to
        // fail, so the Failure Explainer has a real failure to explain
        Assert.assertEquals(driver.getTitle(), "This Title Does Not Exist");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}