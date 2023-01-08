package org.patryk.converter.unit;

public class LengthUnit extends BaseUnit {

    private final double conversionFactor;

    public LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double convertToBase(double value) {
        return value * conversionFactor;
    }

    @Override
    public double convertFromBase(double value) {
        return value / conversionFactor;
    }
}
