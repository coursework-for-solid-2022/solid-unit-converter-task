package org.patryk.converter.unit;

public interface Convertable {
    String getName();

    double convertToBase(double value);
}
