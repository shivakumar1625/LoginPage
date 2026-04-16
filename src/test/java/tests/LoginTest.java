package tests;

import base.BasePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import data.TestData;
import utils.DriverFactory;

public class LoginTest extends BasePage {

    @Test(dataProvider = "loginData", dataProviderClass = TestData.class)
    public void testLogin(String user, String pass) {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();

        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

        if (user.equals("student") && pass.equals("Password123")) {

            Assert.assertTrue(currentUrl.contains("logged-in-successfully"),
                    "Login failed");

        }
        //username empty
        else if (user.isEmpty()) {

            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.toLowerCase().contains("username"),
                    "Username error not shown");
        }
        // pass wrong or empty
        else {

            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.toLowerCase().contains("password"),
                    "Password error not shown");
        }
    }
}