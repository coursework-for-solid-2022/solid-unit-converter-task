package org.patryk.converter.logic;

import org.patryk.converter.unit.Convertable;
import org.patryk.converter.unit.Unit;
import org.patryk.converter.unit.UnitRegistryReadPort;

public class ConversionService {
    private final UnitRegistryReadPort unitRegistry;
    private final UnitConverter unitConverter;

    public ConversionService(UnitRegistryReadPort unitRegistry, UnitConverter unitConverter) {
        this.unitRegistry = unitRegistry;
        this.unitConverter = unitConverter;
    }

    public double convert(double value, String fromUnitName, String toUnitName) {
        Convertable toUnit = unitRegistry.getUnit(Unit.class, fromUnitName, toUnitName);
        return unitConverter.convert(toUnit, value);
    }
}