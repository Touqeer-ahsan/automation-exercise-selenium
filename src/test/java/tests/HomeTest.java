package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class HomeTest extends BaseTest {

    @Test(description = "TC01: Home page opens and user can reach the Login page")
    public void userCanOpenLoginPage() {
        Assert.assertEquals(driver.getTitle(), "Automation Exercise");

        LoginPage loginPage = new HomePage(driver).openLoginPage();

        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");
    }
}
