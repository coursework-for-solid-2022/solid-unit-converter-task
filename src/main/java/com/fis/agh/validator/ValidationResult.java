package com.fis.agh.validator;

public class ValidationResult {
    private final String message;

    public ValidationResult(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
