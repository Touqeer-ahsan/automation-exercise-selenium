package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.HomePage;

public class BaseTest {

    protected static final String BASE_URL = "https://automationexercise.com";

    // Test user ki common details
    protected static final String USER_NAME = "QA Tester";
    protected static final String USER_PASSWORD = "Test@1234";

    protected WebDriver driver;

    // Har test se PEHLE chalta hai: browser kholta hai
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Ad wale domains block, taaki popup ads click na rokein
        options.addArguments("--host-resolver-rules="
                + "MAP *.doubleclick.net 127.0.0.1,"
                + "MAP *.googlesyndication.com 127.0.0.1,"
                + "MAP *.googleadservices.com 127.0.0.1");

        // Browser bina window ke chalane ke liye: mvn test -Dheadless=true
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    // Har test ke BAAD chalta hai: browser band karta hai
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Listener ko failure ke time screenshot lene ke liye driver chahiye
    public WebDriver getDriver() {
        return driver;
    }

    // Helper: naya user banata hai, aakhir me logged in home page milta hai
    protected HomePage registerUser(String email) {
        return new HomePage(driver)
                .openLoginPage()
                .startSignup(USER_NAME, email)
                .fillDetailsAndCreateAccount(USER_PASSWORD)
                .clickContinue();
    }
}
