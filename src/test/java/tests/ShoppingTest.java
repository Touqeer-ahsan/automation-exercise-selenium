package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;

public class ShoppingTest extends BaseTest {

    private static final String PRODUCT = "Blue Top";

    @Test(description = "TC06: All Products page opens and shows products")
    public void allProductsPageShowsProducts() {
        ProductsPage products = new HomePage(driver).openProductsPage();

        Assert.assertEquals(products.getHeading().toUpperCase(), "ALL PRODUCTS");
        Assert.assertFalse(products.getProductNames().isEmpty(), "Product list khali hai");
    }

    @Test(description = "TC07: Search shows the matching product")
    public void searchShowsMatchingProduct() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.search(PRODUCT);

        Assert.assertEquals(products.getHeading().toUpperCase(), "SEARCHED PRODUCTS");
        Assert.assertTrue(products.getProductNames().contains(PRODUCT));
    }

    @Test(description = "TC08: Search with an unknown term shows no products")
    public void searchWithUnknownTermShowsNoProducts() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.search("xyz123abc");

        Assert.assertTrue(products.getProductNames().isEmpty(), "Koi product nahi dikhna chahiye");
    }

    @Test(description = "TC09: Product can be added to the cart")
    public void productCanBeAddedToCart() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.addToCart(PRODUCT);
        Assert.assertEquals(products.getAddedMessage(), "Added!");

        CartPage cart = products.clickViewCart();
        Assert.assertTrue(cart.getProductNames().contains(PRODUCT));
        Assert.assertEquals(cart.getQuantity(PRODUCT), "1");
    }

    @Test(description = "TC10: Adding the same product twice increases quantity and total")
    public void sameProductTwiceIncreasesQuantityAndTotal() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.addToCart(PRODUCT);
        products.clickContinueShopping();
        products.addToCart(PRODUCT);

        CartPage cart = products.clickViewCart();
        Assert.assertEquals(cart.getQuantity(PRODUCT), "2");

        int price = toNumber(cart.getPrice(PRODUCT));
        int total = toNumber(cart.getTotal(PRODUCT));
        Assert.assertEquals(total, price * 2, "Total = price x quantity nahi hai");
    }

    @Test(description = "TC11: Product can be removed from the cart")
    public void productCanBeRemovedFromCart() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.addToCart(PRODUCT);

        CartPage cart = products.clickViewCart();
        cart.removeProduct(PRODUCT);

        Assert.assertTrue(cart.getEmptyCartMessage().contains("Cart is empty!"));
    }

    // Data-driven: ek hi test, alag-alag products ke saath
    @DataProvider(name = "knownProducts")
    public Object[][] knownProducts() {
        return new Object[][] { { "Blue Top" }, { "Men Tshirt" }, { "Sleeveless Dress" } };
    }

    @Test(dataProvider = "knownProducts", description = "TC13: Search finds each known product")
    public void searchFindsKnownProducts(String productName) {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.search(productName);

        Assert.assertTrue(products.getProductNames().contains(productName),
                productName + " search result me nahi mila");
    }

    @Test(description = "TC14: Product detail page shows name, category, price, availability, condition and brand")
    public void productDetailPageShowsInformation() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        ProductDetailPage details = products.openProductDetails(PRODUCT);

        Assert.assertEquals(details.getProductName(), PRODUCT);

        String info = details.getProductInfoText();
        Assert.assertTrue(info.contains("Category:"), "Category nahi dikhi");
        Assert.assertTrue(info.contains("Rs."), "Price nahi dikha");
        Assert.assertTrue(info.contains("Availability:"), "Availability nahi dikhi");
        Assert.assertTrue(info.contains("Condition:"), "Condition nahi dikhi");
        Assert.assertTrue(info.contains("Brand:"), "Brand nahi dikha");
    }

    @Test(description = "TC15: Quantity chosen on the product page is shown in the cart")
    public void quantityFromProductPageIsShownInCart() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        ProductDetailPage details = products.openProductDetails(PRODUCT);

        details.setQuantity(4);
        details.addToCart();
        Assert.assertEquals(details.getAddedMessage(), "Added!");

        CartPage cart = details.clickViewCart();
        Assert.assertEquals(cart.getQuantity(PRODUCT), "4");
    }

    // "Rs. 500" jaise text se sirf number (500) nikalta hai
    private int toNumber(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
