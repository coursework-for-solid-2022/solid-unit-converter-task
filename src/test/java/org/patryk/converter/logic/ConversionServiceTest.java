package org.patryk.converter.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.patryk.converter.factory.UnitFactory;
import org.patryk.converter.unit.Unit;
import org.patryk.converter.unit.UnitRegistry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConversionServiceTest {

    private ConversionService conversionService;

    private static void initLengthUnits(UnitRegistry unitRegistry) {
        UnitFactory unitFactory = new UnitFactory(unitRegistry);

        unitFactory.createUnit("cm", "m", 0.01, Unit::new);
        unitFactory.createUnit("cm", "cm", 1, Unit::new);
        unitFactory.createUnit("cm", "in", 0.3937, Unit::new);
        unitFactory.createUnit("cm", "ft", 0.03281, Unit::new);
    }

    @BeforeEach
    void setUp() {
        UnitRegistry unitRegistry = new UnitRegistry();
        UnitConverter unitConverter = new UnitConverter();

        initLengthUnits(unitRegistry);

        conversionService = new ConversionService(unitRegistry, unitConverter);
    }

    @Test
    void convert_should_return_converted_value() {
        // given
        double value = 5.0;
        String fromUnit = "cm";
        String toUnit = "m";
        // when
        double result = conversionService.convert(value, fromUnit, toUnit);
        // then
        assertThat(result).isEqualTo(0.05);
    }

    @Test
    void convert_should_throw_error_when_unsupported_unit() {
        // given
        double value = 5.0;
        String fromUnit = "notSupported";
        String toUnit = "m";
        // when
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> conversionService.convert(value, fromUnit, toUnit));
        // then
        assertThat(exception).hasMessage("Unrecognized base unit: notSupported");
    }
}