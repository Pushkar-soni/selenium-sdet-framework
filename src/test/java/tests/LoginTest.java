package tests;

import org.testng.annotations.DataProvider;
import base.basetest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends basetest {

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        if (username.equals("Admin") && password.equals("admin123")) {
            // Valid case
            Assert.assertTrue(loginPage.isDashboardVisible(), "Valid login failed");
        } else {
            // Invalid case
            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.toLowerCase().contains("invalid"), "Invalid login not handled");
        }
    }
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"Admin", "admin123"},   // valid
                {"wrong", "wrong"},      // invalid
                {"Admin", "wrong123"}    // invalid
        };
    }
}