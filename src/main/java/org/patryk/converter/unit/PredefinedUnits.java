package org.patryk.converter.unit;

import lombok.Getter;

import java.util.Map;

@Getter
public class PredefinedUnits {
    private static final Map<String, LengthUnit> predefinedLenghtUnits = Map.of(
            "cm", new LengthUnit(1.0),
            "in", new LengthUnit(0.3937007874)
    );
}
