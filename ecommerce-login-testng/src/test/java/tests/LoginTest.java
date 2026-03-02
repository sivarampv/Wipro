package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"validUser", "validPass", "success"},
                {"validUser", "wrongPass", "error"},
                {"wrongUser", "validPass", "error"},
                {"", "", "validation"}
        };
    }

    @Test(dataProvider = "loginData", retryAnalyzer = utils.RetryAnalyzer.class)
    public void testLogin(String user, String pass, String expected) {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pass);

        if (expected.equals("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        }

        else if (expected.equals("error")) {
            Assert.assertEquals(loginPage.getErrorMessage(),
                    "Invalid credentials");
        }

        else if (expected.equals("validation")) {
            Assert.assertEquals(loginPage.getValidationMessage(),
                    "Required fields");
        }
    }
}