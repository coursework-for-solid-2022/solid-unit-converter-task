package org.patryk.converter.unit;

public interface UnitRegistryReadPort {
    Convertable getUnit(Class<? extends Convertable> unitType, String baseName, String name);
}
