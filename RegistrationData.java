package com.main;

public class RegistrationData {
    private boolean registered;
    private String duplicateEmailMsg;
    private boolean mismatchError;

    public RegistrationData(boolean registered, String duplicateEmailMsg, boolean mismatchError) {
        setRegistered(registered);
        setDuplicateEmailMsg(duplicateEmailMsg);
        setMismatchError(mismatchError);
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }

    public String getDuplicateEmailMsg() {
        return duplicateEmailMsg;
    }

    public void setDuplicateEmailMsg(String duplicateEmailMsg) {
        if (duplicateEmailMsg == null || duplicateEmailMsg.trim().isEmpty()) {
            throw new IllegalArgumentException("Duplicate email message cannot be null or empty");
        }
        this.duplicateEmailMsg = duplicateEmailMsg;
    }

    public boolean isMismatchError() {
        return mismatchError;
    }

    public void setMismatchError(boolean mismatchError) {
        this.mismatchError = mismatchError;
    }
}