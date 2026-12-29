package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

// Address details, order review aur comment box wala page
public class CheckoutPage extends BasePage {

    private By deliveryAddress = By.id("address_delivery");
    private By billingAddress = By.id("address_invoice");
    private By orderedProducts = By.cssSelector("td.cart_description h4 a");
    private By commentBox = By.name("message");
    private By placeOrderButton = By.cssSelector("a[href='/payment']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public String getDeliveryAddress() {
        return getText(deliveryAddress);
    }

    public String getBillingAddress() {
        return getText(billingAddress);
    }

    public List<String> getOrderedProductNames() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(orderedProducts));
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(orderedProducts)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public void enterComment(String comment) {
        type(commentBox, comment);
    }

    public PaymentPage placeOrder() {
        click(placeOrderButton);
        return new PaymentPage(driver);
    }
}
