package org.patryk.converter.factory;

import org.patryk.converter.unit.Convertable;
import org.patryk.converter.unit.UnitRegistryWritePort;

public class UnitFactory {
    private final UnitRegistryWritePort unitRegistry;

    public UnitFactory(UnitRegistryWritePort unitRegistry) {
        this.unitRegistry = unitRegistry;
    }

    public <T extends Convertable> T createUnit(String baseUnit, String name, double conversionFactor, ConvertableUnitFactory<T> unitFactory) {
        T unit = unitFactory.createUnit(conversionFactor, name);
        unitRegistry.addUnit(baseUnit, unit);
        return unit;
    }
}
