package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

// "All Products" aur "Searched Products" dono isi page par dikhte hain
public class ProductsPage extends BasePage {

    private By pageHeading = By.cssSelector(".features_items h2.title");
    private By searchBox = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By productNames = By.cssSelector(".features_items .productinfo p");

    // "Added!" wali popup
    private By cartModal = By.id("cartModal");
    private By addedMessage = By.cssSelector("#cartModal .modal-title");
    private By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");
    private By continueShoppingButton = By.cssSelector("#cartModal .close-modal");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // Product ke card ka XPath, product ke naam se dhundhta hai
    private String card(String productName) {
        return "//div[contains(@class,'product-image-wrapper')][.//p[normalize-space()='" + productName + "']]";
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    public void search(String term) {
        type(searchBox, term);
        click(searchButton);
        // Result page load hone tak ruko
        wait.until(ExpectedConditions.textMatches(pageHeading, Pattern.compile("(?i)searched products")));
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(productNames)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    // Product ke upar mouse le jakar "Add to cart" dabata hai
    public void addToCart(String productName) {
        String card = card(productName);

        WebElement cardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(card)));
        new Actions(driver).moveToElement(cardElement).perform();

        click(By.xpath(card + "//div[contains(@class,'overlay-content')]/a[contains(@class,'add-to-cart')]"));
    }

    // "View Product" par click karke detail page kholta hai
    public ProductDetailPage openProductDetails(String productName) {
        click(By.xpath(card(productName) + "//a[contains(@href,'/product_details/')]"));
        return new ProductDetailPage(driver);
    }

    public String getAddedMessage() {
        return getText(addedMessage);
    }

    public CartPage clickViewCart() {
        click(viewCartLink);
        return new CartPage(driver);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartModal));
    }
}
