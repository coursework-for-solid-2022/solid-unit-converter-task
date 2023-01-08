package org.patryk.converter.unit;

public class Unit implements Convertable {
    private final double conversionFactor;
    private final String name;


    public Unit(double conversionFactor, String name) {
        this.conversionFactor = conversionFactor;
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double convertToBase(double value) {
        return value * this.conversionFactor;
    }
}
