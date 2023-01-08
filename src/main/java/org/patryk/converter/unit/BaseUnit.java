package org.patryk.converter.unit;

public abstract class BaseUnit implements Convertable {
    public abstract double convertToBase(double value);

    public abstract double convertFromBase(double value);
}
