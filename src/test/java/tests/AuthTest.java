package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AccountStatusPage;
import pages.HomePage;
import pages.LoginPage;
import utils.DataUtil;

public class AuthTest extends BaseTest {

    @Test(description = "TC02: New user can register and delete the account")
    public void userCanRegisterAndDeleteAccount() {
        String email = DataUtil.uniqueEmail();

        AccountStatusPage created = new HomePage(driver)
                .openLoginPage()
                .startSignup(USER_NAME, email)
                .fillDetailsAndCreateAccount(USER_PASSWORD);
        Assert.assertEquals(created.getCreatedHeading().toUpperCase(), "ACCOUNT CREATED!");

        HomePage home = created.clickContinue();
        Assert.assertTrue(home.getLoggedInText().contains(USER_NAME));

        AccountStatusPage deleted = home.deleteAccount();
        Assert.assertEquals(deleted.getDeletedHeading().toUpperCase(), "ACCOUNT DELETED!");
    }

    @Test(description = "TC03: Valid user can login and logout")
    public void validUserCanLoginAndLogout() {
        String email = DataUtil.uniqueEmail();
        HomePage home = registerUser(email);

        LoginPage loginPage = home.logout();
        Assert.assertEquals(loginPage.getLoginHeading(), "Login to your account");

        home = loginPage.login(email, USER_PASSWORD);
        Assert.assertTrue(home.getLoggedInText().contains(USER_NAME));

        home.deleteAccount(); // safai
    }

    @Test(description = "TC04: Login fails with wrong email and password")
    public void loginFailsWithWrongCredentials() {
        LoginPage loginPage = new HomePage(driver).openLoginPage();
        loginPage.loginExpectingError("wrong@example.com", "wrong123");

        Assert.assertEquals(loginPage.getLoginError(), "Your email or password is incorrect!");
    }

    @Test(description = "TC05: Signup fails with an already registered email")
    public void signupFailsWithExistingEmail() {
        String email = DataUtil.uniqueEmail();
        LoginPage loginPage = registerUser(email).logout();

        loginPage.startSignupExpectingError(USER_NAME, email);
        Assert.assertEquals(loginPage.getSignupError(), "Email Address already exist!");

        loginPage.login(email, USER_PASSWORD).deleteAccount(); // safai
    }

    // Data-driven: ek hi test, alag-alag galat email/password ke saath
    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][] {
            { DataUtil.uniqueEmail("nouser1_"), "abc12345" },
            { DataUtil.uniqueEmail("nouser2_"), "P@ssw0rd!" },
            { DataUtil.uniqueEmail("nouser3_"), "12345678" }
        };
    }

    @Test(dataProvider = "invalidLogins",
            description = "TC12: Login fails for different invalid email/password combinations")
    public void loginFailsForInvalidCombinations(String email, String password) {
        LoginPage loginPage = new HomePage(driver).openLoginPage();
        loginPage.loginExpectingError(email, password);

        Assert.assertEquals(loginPage.getLoginError(), "Your email or password is incorrect!");
    }
}
