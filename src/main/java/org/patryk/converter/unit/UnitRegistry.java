package org.patryk.converter.unit;

import lombok.Value;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Value
public class UnitRegistry implements UnitRegistryReadPort, UnitRegistryWritePort {
    Map<String, UnitsPerBase> units = new HashMap<>();

    @Override
    public void addUnit(String baseUnit, Convertable unit) {
        if (units.get(baseUnit) != null) {
            units.get(baseUnit).addUnit(unit);
        } else {
            UnitsPerBase unitsPerBase = new UnitsPerBase();
            unitsPerBase.addUnit(unit);
            units.put(baseUnit, unitsPerBase);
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
        Set<Convertable> units = new HashSet<>();

        void addUnit(Convertable unit) {
            units.add(unit);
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
