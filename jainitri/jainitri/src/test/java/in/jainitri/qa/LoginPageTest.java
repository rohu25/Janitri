package in.jainitri.qa;

import in.jainitri.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        driver.get(ConfigReader.get("url"));
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty");
    }

    @Test
    public void testPasswordMaskedButton() {
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked by default");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible after toggling");
    }


    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterUsername("randomuser");
        loginPage.enterPassword("randompass");
        loginPage.clickLogin();
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertEquals(errorMsg, "Invalid Credentials", "Error message should be displayed for invalid login");
    }

    @Test
    public void testLoginWithBlankFieldsShowsNotificationDialog() {
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isNotificationDialogPresent(), "Notification dialog should appear when login is attempted with blank fields");
    }


    @Test
    public void testPageElementsPresence() {
        Assert.assertTrue(loginPage.arePageElementsPresent(), "All required page elements should be present");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
