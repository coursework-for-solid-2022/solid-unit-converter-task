package com.fis.agh.domain;

public class ConversionArguments {
    private final Number value;
    private final Unit toBeConverted;
    private final Unit afterConversion;

    public ConversionArguments(Number value, String... input) {
        this.value = value;
        this.toBeConverted = new Unit(input[1]);
        this.afterConversion = new Unit(input[2]);
    }

    public Number getValue() {
        return this.value;
    }

    public String getConversionType() {
        return toBeConverted + " " + afterConversion;
    }

    public String getAfterConversionUnit() {
        return afterConversion.toString();
    }
}
