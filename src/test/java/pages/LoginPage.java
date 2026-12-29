package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Is page par Login form aur New User Signup form, dono hain
public class LoginPage extends BasePage {

    private By loginHeading = By.cssSelector(".login-form h2");
    private By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private By loginButton = By.cssSelector("button[data-qa='login-button']");
    private By loginError = By.cssSelector(".login-form p");

    private By signupName = By.cssSelector("input[data-qa='signup-name']");
    private By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private By signupError = By.cssSelector(".signup-form p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public String getLoginHeading() {
        return getText(loginHeading);
    }

    // Sahi details se login, home page par pahunchta hai
    public HomePage login(String email, String password) {
        submitLogin(email, password);
        return new HomePage(driver);
    }

    // Galat details se login, page wahi rehta hai
    public void loginExpectingError(String email, String password) {
        submitLogin(email, password);
    }

    public String getLoginError() {
        return getText(loginError);
    }

    // Naya user signup shuru karna, Signup page khulta hai
    public SignupPage startSignup(String name, String email) {
        submitSignup(name, email);
        return new SignupPage(driver);
    }

    // Pehle se registered email se signup, error aata hai aur page wahi rehta hai
    public void startSignupExpectingError(String name, String email) {
        submitSignup(name, email);
    }

    public String getSignupError() {
        return getText(signupError);
    }

    private void submitLogin(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
    }

    private void submitSignup(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);
    }
}
