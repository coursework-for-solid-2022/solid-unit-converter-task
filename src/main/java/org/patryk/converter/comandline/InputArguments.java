package org.patryk.converter.comandline;

import lombok.Value;

/**
 * Class represents parsed command line arguments
 */
@Value
public class InputArguments {
    double value;
    String fromUnit;
    String toUnit;

    public String getConversionFlow() {
        return fromUnit.concat("->").concat(toUnit);
    }
}
