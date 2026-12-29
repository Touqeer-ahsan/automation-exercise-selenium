package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// "Account Created!" aur "Account Deleted!" dono pages yahi sambhalta hai
public class AccountStatusPage extends BasePage {

    private By createdHeading = By.cssSelector("h2[data-qa='account-created']");
    private By deletedHeading = By.cssSelector("h2[data-qa='account-deleted']");
    private By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public AccountStatusPage(WebDriver driver) {
        super(driver);
    }

    public String getCreatedHeading() {
        return getText(createdHeading);
    }

    public String getDeletedHeading() {
        return getText(deletedHeading);
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage(driver);
    }
}
