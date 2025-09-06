package in.jainitri.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    @FindBy(id = "formEmail")
    private WebElement usernameField;

    @FindBy(id = "formPassword")
    private WebElement passwordField;

    @FindBy(className = "login-button")
    private WebElement loginButton;

    @FindBy(id = "dashboard")
    private WebElement dashboard;

    @FindBy(css = "img.passowrd-visible")
    private WebElement passwordEyeIcon;

    @FindBy(css = "p.normal-text")
    private WebElement errorMessage;

    @FindBy(className = "login-janitri-logo")
    private WebElement pageTitle;

    @FindBy(css = "div.invalid-credential-div")
    private WebElement notificationDialog;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public boolean isLoginSuccessful() {
        try {
            return dashboard.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Check if login button is enabled
    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    // Check if password is masked
    public boolean isPasswordMasked() {
        return passwordField.getAttribute("type").equals("password");
    }

    // Toggle password visibility
    public void togglePasswordVisibility() {
        passwordEyeIcon.click();
    }

    // Get error message text
    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    // Validate presence of page elements
    public boolean arePageElementsPresent() {
        return usernameField.isDisplayed() && passwordField.isDisplayed() && loginButton.isDisplayed() && passwordEyeIcon.isDisplayed() && pageTitle.isDisplayed();
    }

    // Check if notification dialog is present
    public boolean isNotificationDialogPresent() {
        try {
            return notificationDialog.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
