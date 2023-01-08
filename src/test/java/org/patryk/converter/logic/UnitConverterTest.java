package org.patryk.converter.logic;

import org.junit.jupiter.api.Test;
import org.patryk.converter.unit.Convertable;
import org.patryk.converter.unit.Unit;

import static org.assertj.core.api.Assertions.assertThat;

class UnitConverterTest {

    private final UnitConverter unitConverter = new UnitConverter();

    @Test
    void convert() {
        // given
        Convertable to = new Unit(0.3937, "inch");
        double value = 5.0;
        // when
        double inch = unitConverter.convert(to, value);
        // then
        assertThat(inch).isEqualTo(value * 0.3937);
    }
}