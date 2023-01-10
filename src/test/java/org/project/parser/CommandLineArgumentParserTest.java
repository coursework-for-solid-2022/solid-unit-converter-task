package org.project.parser;

import org.junit.jupiter.api.Test;
import org.project.entity.UnitConversionDetails;

import static org.junit.jupiter.api.Assertions.*;

public class CommandLineArgumentParserTest {

    @Test
    public void shouldThrowExceptionWhenNumberOfArgumentsIsLessThan3() {
        Exception exception = assertThrows(Exception.class, () -> CommandLineArgumentsParser.parse(new String[]{"1", "2"}));
        assertTrue(exception.getMessage().contains("Program should have exactly 3 arguments."));
    }

    @Test
    public void shouldThrowExceptionWhenNumberOfArgumentsIsMoreThan3() {
        Exception exception = assertThrows(Exception.class, () -> CommandLineArgumentsParser.parse(new String[]{"1", "2", "3", "4"}));
        assertTrue(exception.getMessage().contains("Program should have exactly 3 arguments."));
    }

    @Test
    public void shouldThrowExceptionWhenFirstArgumentIsNotAnInteger() {
        Exception exception = assertThrows(Exception.class, () -> CommandLineArgumentsParser.parse(new String[]{"CM", "2", "3"}));
        assertTrue(exception.getMessage().contains("Invalid first argument (should be of type Integer)."));
    }

    @Test
    public void shouldParseCorrectlyWhenNumberOfArgumentsIsCorrectAndFirstArgumentIsInteger() {
        UnitConversionDetails unitConversionDetails = assertDoesNotThrow(() -> CommandLineArgumentsParser.parse(new String[]{"1", "cm", "in"}));
        assertEquals(unitConversionDetails.toUnit(), "in");
        assertEquals(unitConversionDetails.fromUnit(), "cm");
        assertEquals(unitConversionDetails.amountToConvert(), 1);
    }
}
