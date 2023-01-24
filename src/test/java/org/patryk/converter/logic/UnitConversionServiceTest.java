package org.patryk.converter.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.patryk.converter.comandline.InputArguments;
import org.patryk.converter.comandline.UnitConversionService;
import org.patryk.converter.domain.UnitRegistry;
import org.patryk.converter.exception.UnrecognizedUnitConversionFlowException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UnitConversionServiceTest {

    private UnitConversionService unitConversionService;

    @BeforeEach
    void setUp() {
        UnitRegistry unitRegistry = new UnitRegistry();
        unitConversionService = new UnitConversionService(unitRegistry);
    }

    @Test
    void convert_should_return_converted_value() {
        // given
        double value = 5.0;
        String fromUnit = "cm";
        String toUnit = "in";
        InputArguments inputArguments = new InputArguments(value, fromUnit, toUnit);
        // when
        double result = unitConversionService.convert(inputArguments);
        // then
        assertThat(result).isEqualTo(1.968503935);
    }

    @Test
    void convert_should_throw_error_when_unsupported_unit() {
        // given
        double value = 5.0;
        String fromUnit = "notSupported";
        String toUnit = "m";
        InputArguments inputArguments = new InputArguments(value, fromUnit, toUnit);
        // when
        UnrecognizedUnitConversionFlowException exception = assertThrows(UnrecognizedUnitConversionFlowException.class,
                () -> unitConversionService.convert(inputArguments));
        // then
        assertThat(exception).hasMessage(
                String.format("[From]->[To] Unit conversion flow is not registered, provided= %s",
                        inputArguments.getConversionFlow()));
    }
}