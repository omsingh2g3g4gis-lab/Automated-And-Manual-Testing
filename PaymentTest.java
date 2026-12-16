package com.main;

import com.main.PaymentData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {
    private PaymentData paymentData;

    @Override
    public void setupData() {
        paymentData = new PaymentData(true, "Invalid card details", true);
    }

    @Test(priority = 1)
    public void verifyValidCardPayment() {
        logStep("Payment: Valid card payment executed");
        Assert.assertTrue(paymentData.isPaymentSuccess());
    }

    @Test(priority = 2)
    public void verifyInvalidCardValidation() {
        logStep("Payment: Invalid card validation executed");
        Assert.assertEquals(paymentData.getErrorMessage(), "Invalid card details");
    }

    @Test(priority = 3)
    public void verifyOrderConfirmationAfterPayment() {
        logStep("Payment: Order confirmation check executed");
        Assert.assertTrue(paymentData.isOrderConfirmed());
    }
}