package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderConfirmationPage extends BasePage {

    private By orderPlacedHeading = By.cssSelector("h2[data-qa='order-placed']");
    // Heading ke theek baad wala paragraph: "Congratulations! Your order has been confirmed!"
    private By confirmationMessage = By.xpath("//h2[@data-qa='order-placed']/following::p[1]");
    private By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getOrderPlacedHeading() {
        return getText(orderPlacedHeading);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage(driver);
    }
}
