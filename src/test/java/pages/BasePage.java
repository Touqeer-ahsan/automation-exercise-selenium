package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

// Saare pages ke common kaam yahan: explicit wait wale helpers + header ke links
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Header ke elements, ye har page par hote hain
    private By loggedInText = By.xpath("//a[contains(.,'Logged in as')]");
    private By logoutLink = By.cssSelector("a[href='/logout']");
    private By deleteAccountLink = By.cssSelector("a[href='/delete_account']");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------- Header actions (har page se) ----------

    public String getLoggedInText() {
        return getText(loggedInText);
    }

    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }

    public AccountStatusPage deleteAccount() {
        click(deleteAccountLink);
        return new AccountStatusPage(driver);
    }

    // ---------- Common helpers ----------

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            // Ad ya popup beech me aa jaye to JavaScript se click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        box.clear();
        box.sendKeys(text);
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected void selectByText(By locator, String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Select(dropdown).selectByVisibleText(visibleText);
    }
}
