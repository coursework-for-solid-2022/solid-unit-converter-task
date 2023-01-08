package org.patryk.converter.unit;

import java.util.HashMap;
import java.util.Map;

public class LengthUnitContainer {
    private final Map<String, LengthUnit> unitMap;

    public LengthUnitContainer() {
        unitMap = new HashMap<>();
    }

    public LengthUnitContainer(Map<String, LengthUnit> unitMap) {
        this.unitMap = unitMap;
    }

    public void addUnit(String name, LengthUnit unit) {
        this.unitMap.put(name, unit);
    }

    public LengthUnit getUnit(String name) {
        return this.unitMap.get(name);
    }
}
