package org.patryk.converter.unit;

import lombok.Value;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UnitRegistry implements UnitRegistryReadPort, UnitRegistryWritePort {
    private final Map<String, UnitsPerBase> units = new HashMap<>();

    @Override
    public void addUnit(String baseUnit, Convertable unit) {
        if (units.get(baseUnit) != null) {
            units.get(baseUnit).addUnit(unit);
        } else {
            units.put(baseUnit, new UnitsPerBase().addUnit(unit));
        }
    }

    @Override
    public Convertable getUnit(Class<? extends Convertable> unitType, String baseName, String name) {
        UnitsPerBase convertibles = units.get(baseName);
        if (convertibles != null) {
            return convertibles.findByName(unitType, name);
        } else {
            throw new IllegalArgumentException("Unrecognized base unit: " + baseName);
        }
    }

    @Value
    static private class UnitsPerBase {
        List<Convertable> units = new ArrayList<>();

        UnitsPerBase addUnit(Convertable unit) {
            units.add(unit);
            return this;
        }

        Convertable findByName(Class<?> unitType, String name) {
            for (Convertable unit : units) {
                if (unit.getClass().equals(unitType) && unit.getName().equals(name)) {
                    return unit;
                }
            }
            throw new IllegalArgumentException("Unrecognized unit: " + unitType.getName() + " " + name);
        }

    }
}
