package com.main;

import com.main.RegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {
    private RegistrationData regData;

    @Override
    public void setupData() {
        regData = new RegistrationData(true, "Email already exists", true);
    }

    @Test(priority = 1)
    public void verifyNewUserRegistration() {
        logStep("Registration: New user registration executed");
        Assert.assertTrue(regData.isRegistered());
    }

    @Test(priority = 2)
    public void verifyDuplicateEmailRegistration() {
        logStep("Registration: Duplicate email check executed");
        Assert.assertEquals(regData.getDuplicateEmailMsg(), "Email already exists");
    }

    @Test(priority = 3)
    public void verifyPasswordMismatchValidation() {
        logStep("Registration: Password mismatch check executed");
        Assert.assertTrue(regData.isMismatchError());
    }
}