package org.patryk.converter.logic;

import lombok.RequiredArgsConstructor;
import org.patryk.converter.unit.Convertable;
import org.patryk.converter.unit.Unit;
import org.patryk.converter.unit.UnitRegistryReadPort;

@RequiredArgsConstructor
public class ConversionService {
    private final UnitRegistryReadPort unitRegistry;
    private final UnitConverter unitConverter;

    public double convert(double value, String fromUnitName, String toUnitName) {
        Convertable toUnit = unitRegistry.getUnit(Unit.class, fromUnitName, toUnitName);
        return unitConverter.convert(toUnit, value);
    }
}