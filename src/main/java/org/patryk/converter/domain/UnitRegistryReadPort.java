package org.patryk.converter.domain;

public interface UnitRegistryReadPort {
    UnitConversionRatio getUnit(String conversionUnits);
}
