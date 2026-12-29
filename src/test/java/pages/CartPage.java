package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private By productNames = By.cssSelector("#cart_info_table td.cart_description h4 a");
    private By emptyCartMessage = By.id("empty_cart");

    private By proceedToCheckoutButton = By.cssSelector("a.check_out");
    private By checkoutModalMessage = By.cssSelector("#checkoutModal .modal-body p");
    private By registerLoginLink = By.cssSelector("#checkoutModal a[href='/login']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Product ki poori row ka XPath, naam se dhundhta hai
    private String row(String productName) {
        return "//tr[.//td[contains(@class,'cart_description')]//a[normalize-space()='" + productName + "']]";
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productNames));
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(productNames)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public String getPrice(String productName) {
        return getText(By.xpath(row(productName) + "//td[contains(@class,'cart_price')]/p"));
    }

    public String getQuantity(String productName) {
        return getText(By.xpath(row(productName) + "//td[contains(@class,'cart_quantity')]/button"));
    }

    public String getTotal(String productName) {
        return getText(By.xpath(row(productName) + "//td[contains(@class,'cart_total')]/p"));
    }

    public void removeProduct(String productName) {
        click(By.xpath(row(productName) + "//a[contains(@class,'cart_quantity_delete')]"));
    }

    public String getEmptyCartMessage() {
        return getText(emptyCartMessage);
    }

    // Logged in user: seedha checkout page khulta hai
    public CheckoutPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }

    // Guest user: checkout ki jagah "Register / Login" popup aata hai
    public void proceedToCheckoutAsGuest() {
        click(proceedToCheckoutButton);
    }

    public String getCheckoutModalMessage() {
        return getText(checkoutModalMessage);
    }

    public LoginPage clickRegisterLoginInModal() {
        click(registerLoginLink);
        return new LoginPage(driver);
    }
}
