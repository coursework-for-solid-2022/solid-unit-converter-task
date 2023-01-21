package org.patryk.converter.exception;

public class InvalidNumberOfArgumentsException extends RuntimeException {
    private static final String ERROR_MESSAGE = "Required 3 arguments but found: %d";

    public InvalidNumberOfArgumentsException(int value) {
        super(String.format(ERROR_MESSAGE, value));
    }
}
