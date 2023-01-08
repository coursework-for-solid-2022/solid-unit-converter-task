package org.patryk.converter.logic;

import org.patryk.converter.unit.BaseUnit;
import org.patryk.converter.unit.Convertable;

import java.util.HashMap;
import java.util.Map;

public class UnitConverter {
    private final Map<Class<? extends Convertable>, Convertable> baseUnits = new HashMap<>();

    public <T extends Convertable> void addUnit(Class<? extends BaseUnit> unitType, T baseUnit) {
        baseUnits.put(unitType, baseUnit);
    }

    public double convert(double value, Convertable fromUnit, Convertable toUnit) {
        Convertable baseUnit = baseUnits.get(fromUnit.getClass());
        if (baseUnit == null) {
            throw new IllegalArgumentException("Unrecognized unit type: " + fromUnit.getClass().getName());
        }
        double baseValue = fromUnit.convertToBase(value);
        return toUnit.convertFromBase(baseValue);
    }
}
