package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.OrderConfirmationPage;
import pages.PaymentPage;
import pages.ProductsPage;
import pages.SignupPage;
import utils.DataUtil;

public class CheckoutTest extends BaseTest {

    private static final String PRODUCT = "Blue Top";

    @Test(description = "TC16: Guest user is asked to register or login at checkout")
    public void guestCheckoutAsksToLogin() {
        ProductsPage products = new HomePage(driver).openProductsPage();
        products.addToCart(PRODUCT);

        CartPage cart = products.clickViewCart();
        cart.proceedToCheckoutAsGuest();
        Assert.assertTrue(cart.getCheckoutModalMessage().contains("Register / Login account to proceed on checkout"));

        LoginPage loginPage = cart.clickRegisterLoginInModal();
        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");
    }

    @Test(description = "TC17: Checkout page shows the registered address and the ordered product")
    public void checkoutPageShowsAddressAndProduct() {
        HomePage home = registerUser(DataUtil.uniqueEmail());

        ProductsPage products = home.openProductsPage();
        products.addToCart(PRODUCT);
        CheckoutPage checkout = products.clickViewCart().proceedToCheckout();

        String delivery = checkout.getDeliveryAddress();
        Assert.assertTrue(delivery.contains(SignupPage.FIRST_NAME + " " + SignupPage.LAST_NAME), "Naam match nahi hua");
        Assert.assertTrue(delivery.contains(SignupPage.ADDRESS1), "Address1 match nahi hua");
        Assert.assertTrue(delivery.contains(SignupPage.CITY), "City match nahi hui");
        Assert.assertTrue(delivery.contains(SignupPage.COUNTRY), "Country match nahi hui");
        Assert.assertTrue(delivery.contains(SignupPage.MOBILE), "Mobile match nahi hua");

        // Billing address bhi wahi hona chahiye
        Assert.assertTrue(checkout.getBillingAddress().contains(SignupPage.ADDRESS1), "Billing address alag hai");

        Assert.assertTrue(checkout.getOrderedProductNames().contains(PRODUCT));

        checkout.deleteAccount(); // safai
    }

    @Test(description = "TC18: Logged in user can place an order end to end")
    public void userCanPlaceOrder() {
        HomePage home = registerUser(DataUtil.uniqueEmail());

        ProductsPage products = home.openProductsPage();
        products.addToCart(PRODUCT);
        CheckoutPage checkout = products.clickViewCart().proceedToCheckout();

        checkout.enterComment("Please deliver between 10 AM and 6 PM");
        PaymentPage payment = checkout.placeOrder();

        OrderConfirmationPage confirmation =
                payment.payAndConfirm(USER_NAME, "4111111111111111", "123", "12", "2030");

        Assert.assertEquals(confirmation.getOrderPlacedHeading().toUpperCase(), "ORDER PLACED!");
        Assert.assertTrue(confirmation.getConfirmationMessage().contains("Congratulations"));

        confirmation.deleteAccount(); // safai
    }
}
