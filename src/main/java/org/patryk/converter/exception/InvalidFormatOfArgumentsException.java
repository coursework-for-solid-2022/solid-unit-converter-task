package org.patryk.converter.exception;

public class InvalidFormatOfArgumentsException extends RuntimeException {
    private static final String ERROR_MESSAGE = "Required format: (<number> <string> <string>), but %s";

    public InvalidFormatOfArgumentsException(String message) {
        super(String.format(ERROR_MESSAGE, message));
    }
}
