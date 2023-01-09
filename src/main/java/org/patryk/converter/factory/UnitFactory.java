package org.patryk.converter.factory;

import lombok.RequiredArgsConstructor;
import org.patryk.converter.unit.Convertable;
import org.patryk.converter.unit.UnitRegistryWritePort;

@RequiredArgsConstructor
public class UnitFactory {
    private final UnitRegistryWritePort unitRegistry;

    /**
     * Factory method to create and register created unit
     *
     * @param unitFactory - reference to creator passed so that we can add new classes that implements Convertable interface
     */
    public <T extends Convertable> T createUnit(String baseUnit, String name, double conversionFactor, ConvertableUnitFactory<T> unitFactory) {
        T unit = unitFactory.createUnit(conversionFactor, name);
        unitRegistry.addUnit(baseUnit, unit);
        return unit;
    }
}
