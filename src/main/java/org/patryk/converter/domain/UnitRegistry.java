package org.patryk.converter.domain;

import lombok.Value;
import org.patryk.converter.exception.UnrecognizedUnitConversionFlowException;

import java.util.Map;
import java.util.Optional;

/**
 * Class that store all registered units. It provides a way to initialize predefined conversions and get desired operation.
 */
@Value
public class UnitRegistry implements UnitRegistryReadPort {
    Map<String, UnitConversionRatio> units = Map.of(
            "kg->lb", new UnitConversionRatio(2.20462262),
            "lb->kg", new UnitConversionRatio(0.45359237),
            "cm->in", new UnitConversionRatio(0.393700787),
            "in->cm", new UnitConversionRatio(2.54));

    @Override
    public UnitConversionRatio getUnit(String conversionUnits) {
        UnitConversionRatio ratio = units.get(conversionUnits);
        return Optional.ofNullable(ratio)
                .orElseThrow(() -> new UnrecognizedUnitConversionFlowException(conversionUnits));
    }
}
