package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By signupLoginLink = By.cssSelector("a[href='/login']");
    private By productsLink = By.cssSelector("a[href='/products']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage openLoginPage() {
        click(signupLoginLink);
        return new LoginPage(driver);
    }

    public ProductsPage openProductsPage() {
        click(productsLink);
        return new ProductsPage(driver);
    }
}
