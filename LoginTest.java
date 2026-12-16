package com.main;

import com.main.LoginData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private LoginData loginData;

    @Override
    public void setupData() {
        loginData = new LoginData("Dashboard", "Dashboard", true, true);
    }

    @Test(priority = 1)
    public void verifyValidLogin() {
        logStep("Login: Valid credentials test executed");
        Assert.assertEquals(loginData.getActualPage(), loginData.getExpectedPage());
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {
        logStep("Login: Invalid credentials error check executed");
        Assert.assertTrue(loginData.isErrorDisplayed());
    }

    @Test(priority = 3)
    public void verifyEmptyFieldsLogin() {
        logStep("Login: Empty username/password validation executed");
        Assert.assertTrue(loginData.isValidationShown());
    }
}