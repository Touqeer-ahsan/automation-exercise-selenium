package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    private By productInfo = By.cssSelector(".product-information");
    private By productName = By.cssSelector(".product-information h2");
    private By quantityInput = By.id("quantity");
    private By addToCartButton = By.cssSelector("button.cart");

    private By addedMessage = By.cssSelector("#cartModal .modal-title");
    private By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    // Name ke neeche ka poora text: Category, price, availability, condition, brand
    public String getProductInfoText() {
        return getText(productInfo);
    }

    public void setQuantity(int quantity) {
        type(quantityInput, String.valueOf(quantity));
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public String getAddedMessage() {
        return getText(addedMessage);
    }

    public CartPage clickViewCart() {
        click(viewCartLink);
        return new CartPage(driver);
    }
}
