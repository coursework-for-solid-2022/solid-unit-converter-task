package org.project.converter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.context.ConverterContext;
import org.project.entity.UnitConversionDetails;

import static org.junit.jupiter.api.Assertions.*;

public class UnitConverterTest {
    private ConverterContext converterContext;
    private UnitConverter unitConverter;

    @BeforeEach
    public void init() {
        converterContext = new ConverterContext();
        unitConverter = new UnitConverter(converterContext);
    }

    @Test
    public void shouldThrowExceptionIfPhysicalQuantitiesOfConvertedUnitsDoNotMatch() {
        UnitConversionDetails unitConversionDetails = new UnitConversionDetails(100, "cm", "kg");
        Exception exception = assertThrows(Exception.class, () -> unitConverter.convert(unitConversionDetails));
        assertTrue(exception.getMessage().contains("Error: cannot convert unit of symbol: "));
    }

    @Test
    public void shouldConvertCorrectlyIfPhysicalQuantitiesOfConvertedUnitsMatch() {
        UnitConversionDetails unitConversionDetails = new UnitConversionDetails(100, "cm", "in");
        Double result = assertDoesNotThrow(() -> unitConverter.convert(unitConversionDetails));
        assertEquals(result, 39.37);
    }

}
