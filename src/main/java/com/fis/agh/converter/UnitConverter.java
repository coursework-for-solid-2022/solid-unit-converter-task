package com.fis.agh.converter;

import com.fis.agh.domain.ConversionArguments;

import java.util.Map;

public class UnitConverter {
    private final Map<String, Double> conversionTypeByRatio;

    public UnitConverter(Map<String, Double> conversionTypeByRatio) {
        this.conversionTypeByRatio = conversionTypeByRatio;
    }

    public double convert(ConversionArguments arguments) {
        Number number = arguments.getValue();
        String conversionType = arguments.getConversionType();
        return conversionTypeByRatio.get(conversionType) * number.doubleValue();
    }
}
