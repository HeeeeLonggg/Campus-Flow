package com.wwhy.vo;

public class RegistrationResult {
    private final boolean success;
    private final Integer remainingCapacity;
    private final String message;

    private RegistrationResult(boolean success, Integer remainingCapacity, String message) {
        this.success = success;
        this.remainingCapacity = remainingCapacity;
        this.message = message;
    }

    public static RegistrationResult success(int remainingCapacity) {
        return new RegistrationResult(true, remainingCapacity, "registration succeeded");
    }

    public static RegistrationResult failure(String message) {
        return new RegistrationResult(false, null, message);
    }

    public boolean isSuccess() { return success; }
    public Integer getRemainingCapacity() { return remainingCapacity; }
    public String getMessage() { return message; }
}
