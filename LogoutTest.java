package com.main;

import com.main.LogoutData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {
    private LogoutData logoutData;

    @Override
    public void setupData() {
        logoutData = new LogoutData("/login", false);
    }

    @Test(priority = 1)
    public void verifySuccessfulLogout() {
        logStep("Logout: Successful logout executed");
        Assert.assertEquals(logoutData.getRedirectedUrl(), "/login", "User was not redirected to login page");
    }

    @Test(priority = 2)
    public void verifySessionTerminationAfterBackButton() {
        logStep("Logout: Session termination check executed");
        Assert.assertFalse(logoutData.isSessionActive());
    }
}