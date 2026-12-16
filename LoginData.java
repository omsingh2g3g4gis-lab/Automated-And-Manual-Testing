package com.main;

public class LoginData {
    private String expectedPage;
    private String actualPage;
    private boolean errorDisplayed;
    private boolean validationShown;

    public LoginData(String expectedPage, String actualPage, boolean errorDisplayed, boolean validationShown) {
        this.expectedPage = expectedPage;
        this.actualPage = actualPage;
        this.errorDisplayed = errorDisplayed;
        this.validationShown = validationShown;
    }

    public String getExpectedPage() { 
    	return expectedPage; 
    	}
    public void setExpectedPage(String expectedPage) { 
    	this.expectedPage = expectedPage; 
    	}

    public String getActualPage() { return actualPage; }
    public void setActualPage(String actualPage) { this.actualPage = actualPage; }

    public boolean isErrorDisplayed() { return errorDisplayed; }
    public void setErrorDisplayed(boolean errorDisplayed) { this.errorDisplayed = errorDisplayed; }

    public boolean isValidationShown() { return validationShown; }
    public void setValidationShown(boolean validationShown) { this.validationShown = validationShown; }
}