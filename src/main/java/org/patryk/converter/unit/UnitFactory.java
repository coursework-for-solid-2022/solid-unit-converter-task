package org.patryk.converter.unit;

import org.patryk.converter.logic.UnitConverter;

import java.util.function.Function;

public class UnitFactory {
    private final UnitConverter unitConverter;

    public UnitFactory(UnitConverter unitConverter) {
        this.unitConverter = unitConverter;
    }


    public <T extends BaseUnit> T createUnit(Class<? extends BaseUnit> unitType, String name, double factory, Function<Double, T> unitFactory) {
        T unit = unitFactory.apply(factory);
        registerUnit(unitType, unit, name);
        return unit;
    }

    private <T extends Convertable> void registerUnit(Class<? extends BaseUnit> unitType, BaseUnit unit, String name) {
        unitConverter.addUnit(unitType, unit);
        UnitRegistry.getInstance().addUnit(unitType, name, unit);
    }

}
