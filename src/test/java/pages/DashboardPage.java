package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class DashboardPage {
    private WebDriver driver;
    private By widgetContainer = By.className("widget");
    private By filterDropdown = By.id("filter-dropdown");
    private By sortButton = By.id("sort-btn");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getWidgets() {
        return driver.findElements(widgetContainer);
    }

    public void applyFilter(String filterValue) {
        driver.findElement(filterDropdown).sendKeys(filterValue);
    }

    public void clickSort() {
        driver.findElement(sortButton).click();
    }
}