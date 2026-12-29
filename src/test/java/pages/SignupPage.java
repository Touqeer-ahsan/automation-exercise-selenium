package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// "Enter Account Information" wala form
public class SignupPage extends BasePage {

    // Form me bhari jaane wali details (checkout test inhi se address match karta hai)
    public static final String FIRST_NAME = "QA";
    public static final String LAST_NAME = "Tester";
    public static final String COMPANY = "Test Company";
    public static final String ADDRESS1 = "12 Test Street";
    public static final String ADDRESS2 = "Near Test Park";
    public static final String COUNTRY = "India";
    public static final String STATE = "Test State";
    public static final String CITY = "Test City";
    public static final String ZIPCODE = "123456";
    public static final String MOBILE = "9999999999";

    private By titleMr = By.id("id_gender1");
    private By password = By.id("password");
    private By day = By.id("days");
    private By month = By.id("months");
    private By year = By.id("years");
    private By newsletter = By.id("newsletter");
    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");
    private By company = By.id("company");
    private By address1 = By.id("address1");
    private By address2 = By.id("address2");
    private By country = By.id("country");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zipcode = By.id("zipcode");
    private By mobile = By.id("mobile_number");
    private By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    // Poora form bharkar Create Account dabata hai
    public AccountStatusPage fillDetailsAndCreateAccount(String userPassword) {
        click(titleMr);
        type(password, userPassword);
        selectByText(day, "10");
        selectByText(month, "May");
        selectByText(year, "1995");
        click(newsletter);
        type(firstName, FIRST_NAME);
        type(lastName, LAST_NAME);
        type(company, COMPANY);
        type(address1, ADDRESS1);
        type(address2, ADDRESS2);
        selectByText(country, COUNTRY);
        type(state, STATE);
        type(city, CITY);
        type(zipcode, ZIPCODE);
        type(mobile, MOBILE);
        click(createAccountButton);
        return new AccountStatusPage(driver);
    }
}
