package org.patryk.converter.domain;

import lombok.Value;

@Value
class UnitConversionRatio implements ConvertingUnits {
    double conversionFactor;

    @Override
    public double convertToSelf(double value) {
        return value * this.conversionFactor;
    }
}
