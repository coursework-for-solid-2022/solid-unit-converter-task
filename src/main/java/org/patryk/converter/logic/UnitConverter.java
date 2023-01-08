package org.patryk.converter.logic;

import org.patryk.converter.unit.Convertable;

public class UnitConverter {

    public double convert(Convertable toUnit, double value) {
        return toUnit.convertToBase(value);
    }
}
