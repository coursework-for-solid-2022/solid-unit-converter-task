package org.patryk.converter.unit;

import lombok.Value;

@Value
public class Unit implements Convertable {
    double conversionFactor;
    String name;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double convertToBase(double value) {
        return value * this.conversionFactor;
    }
}
