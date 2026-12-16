package com.main;

public class PaymentData {
    private boolean paymentSuccess;
    private String errorMessage;
    private boolean orderConfirmed;

    public PaymentData(boolean paymentSuccess, String errorMessage, boolean orderConfirmed) {
        setPaymentSuccess(paymentSuccess);
        setErrorMessage(errorMessage);
        setOrderConfirmed(orderConfirmed);
    }

    public boolean isPaymentSuccess() {
        return paymentSuccess;
    }

    public void setPaymentSuccess(boolean paymentSuccess) {
        this.paymentSuccess = paymentSuccess;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        if (errorMessage == null || errorMessage.trim().isEmpty()) {
            throw new IllegalArgumentException("Error message cannot be null or empty");
        }
        this.errorMessage = errorMessage;
    }

    public boolean isOrderConfirmed() {
        return orderConfirmed;
    }

    public void setOrderConfirmed(boolean orderConfirmed) {
        this.orderConfirmed = orderConfirmed;
    }
}