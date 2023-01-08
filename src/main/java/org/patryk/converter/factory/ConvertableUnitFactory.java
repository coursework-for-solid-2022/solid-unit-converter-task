package org.patryk.converter.factory;

import org.patryk.converter.unit.Convertable;

public interface ConvertableUnitFactory<T extends Convertable> {
    T createUnit(double conversionFactor, String name);
}
