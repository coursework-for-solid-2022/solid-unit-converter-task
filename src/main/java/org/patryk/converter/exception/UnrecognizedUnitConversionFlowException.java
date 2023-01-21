package org.patryk.converter.exception;

public class UnrecognizedUnitConversionFlowException extends RuntimeException {
    private static final String ERROR_MESSAGE = "[From]->[To] Unit conversion flow is not registered, provided= %s";

    public UnrecognizedUnitConversionFlowException(String unit) {
        super(String.format(ERROR_MESSAGE, unit));
    }
}
