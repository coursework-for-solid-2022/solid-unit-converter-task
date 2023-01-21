package org.patryk.converter.exception;

public class FirstArgumentNotNumberException extends RuntimeException {
    private static final String ERROR_MESSAGE = "First argument not number = %s";

    public FirstArgumentNotNumberException(String message) {
        super(String.format(ERROR_MESSAGE, message));
    }

    public FirstArgumentNotNumberException(String message, Throwable e) {
        super(String.format(ERROR_MESSAGE, message), e);
    }
}
