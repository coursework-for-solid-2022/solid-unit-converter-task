package org.patryk.converter.unit;

import java.util.HashMap;
import java.util.Map;

public class UnitRegistry {
    private static final UnitRegistry INSTANCE = new UnitRegistry();

    private final Map<Class<? extends Convertable>, Map<String, Convertable>> unitsByType;

    private UnitRegistry() {
        unitsByType = new HashMap<>();
    }

    public static UnitRegistry getInstance() {
        return INSTANCE;
    }

    public <T extends Convertable> void addUnit(Class<? extends BaseUnit> unitType, String name, T unit) {
        Map<String, Convertable> units = unitsByType.computeIfAbsent(unitType, k -> new HashMap<>());
        units.put(name, unit);
    }

    public <T extends Convertable> T getUnit(Class<T> unitType, String name) {
        Map<String, Convertable> units = unitsByType.get(unitType);
        if (units == null) {
            throw new IllegalArgumentException("Unrecognized unit type: " + unitType.getName());
        }
        T unit = unitType.cast(units.get(name));
        if (unit == null) {
            throw new IllegalArgumentException("Unrecognized unit name: " + name);
        }
        return unit;
    }
}