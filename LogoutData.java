package com.main;

public class LogoutData {
    private String redirectedUrl;
    private boolean sessionActive;

    public LogoutData(String redirectedUrl, boolean sessionActive) {
        setRedirectedUrl(redirectedUrl);
        setSessionActive(sessionActive);
    }

    public String getRedirectedUrl() {
        return redirectedUrl;
    }

    public void setRedirectedUrl(String redirectedUrl) {
        if (redirectedUrl == null || !redirectedUrl.startsWith("/")) {
            throw new IllegalArgumentException("Redirected URL must start with '/'");
        }
        this.redirectedUrl = redirectedUrl;
    }

    public boolean isSessionActive() {
        return sessionActive;
    }

    public void setSessionActive(boolean sessionActive) {
        this.sessionActive = sessionActive;
    }
}