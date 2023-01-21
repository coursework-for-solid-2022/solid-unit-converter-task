package org.patryk.converter.logic;

import lombok.RequiredArgsConstructor;
import org.patryk.converter.comandline.InputArguments;
import org.patryk.converter.domain.ConvertingUnits;
import org.patryk.converter.domain.UnitRegistryReadPort;

@RequiredArgsConstructor
public class UnitConversionService {
    private final UnitRegistryReadPort unitRegistry;

    public double convert(InputArguments conversionArguments) {
        ConvertingUnits toUnit = unitRegistry.getUnit(conversionArguments.getConversionFlow());
        return toUnit.convertToSelf(conversionArguments.getValue());
    }
}