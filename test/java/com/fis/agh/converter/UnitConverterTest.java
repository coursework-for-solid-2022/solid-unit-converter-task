package com.fis.agh.converter;

import com.fis.agh.domain.ConversionArguments;
import org.junit.Assert;
import org.junit.Test;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

public class UnitConverterTest {
    private final UnitConverter converter = new UnitConverter(getBasicConversions());

    @Test
    public void shouldConvertKilogramsToPounds() {
        String[] givenKilogramsToPoundsInput = new String[]{"1", "kg", "lb"};
        Number valueToBeConverted = parseNumber(givenKilogramsToPoundsInput[0]);
        ConversionArguments kilogramsToPoundsArguments =
                new ConversionArguments(valueToBeConverted, givenKilogramsToPoundsInput);

        double result = converter.convert(kilogramsToPoundsArguments);
        double expected = 2.2046244202;

        Assert.assertEquals(expected, result, 0.00001);
    }

    @Test
    public void shouldConvertPoundsToKilograms() {
        String[] givenPoundsToKilogramsInput = new String[]{"1", "lb", "kg"};
        Number valueToBeConverted = parseNumber(givenPoundsToKilogramsInput[0]);
        ConversionArguments poundsToKilogramsArguments =
                new ConversionArguments(valueToBeConverted, givenPoundsToKilogramsInput);

        double result = converter.convert(poundsToKilogramsArguments);
        double expected = 0.453592;

        Assert.assertEquals(expected, result, 0.0001);
    }

    @Test
    public void shouldConvertCentimetersToInches() {
        String[] givenCentimetersToInchesInput = new String[]{"666", "cm", "in"};
        Number valueToBeConverted = parseNumber(givenCentimetersToInchesInput[0]);
        ConversionArguments centimetersToInchesArguments =
                new ConversionArguments(valueToBeConverted, givenCentimetersToInchesInput);

        double result = converter.convert(centimetersToInchesArguments);
        double expected = 262.204724142;

        Assert.assertEquals(expected, result, 0.0001);
    }

    @Test
    public void shouldConvertInchesToCentimeters() {
        String[] givenInchesToCentimetersInput = new String[]{"1", "in", "cm"};
        Number valueToBeConverted = parseNumber(givenInchesToCentimetersInput[0]);
        ConversionArguments inchesToCentimetersArguments =
                new ConversionArguments(valueToBeConverted, givenInchesToCentimetersInput);

        double result = converter.convert(inchesToCentimetersArguments);
        double expected = 2.54;

        Assert.assertEquals(expected, result, 0.0001);
    }

    @Test
    public void shouldNotConvertCentimetersToMeters() {
        String[] givenCentimetersToMetersInput = new String[]{"1", "cm", "m"};
        Number valueToBeConverted = parseNumber(givenCentimetersToMetersInput[0]);
        ConversionArguments centimetersToMetersArguments =
                new ConversionArguments(valueToBeConverted, givenCentimetersToMetersInput);

        Assert.assertThrows(NullPointerException.class, () -> converter.convert(centimetersToMetersArguments));
    }

    private Map<String, Double> getBasicConversions() {
        Map<String, Double> conversionTypeByRatio = new HashMap<>();
        conversionTypeByRatio.put("kg lb", 2.20462262);
        conversionTypeByRatio.put("lb kg", 0.45359237);
        conversionTypeByRatio.put("cm in", 0.393700787);
        conversionTypeByRatio.put("in cm", 2.54);
        return conversionTypeByRatio;
    }

    private Number parseNumber(String value) {
        try {
            return NumberFormat.getInstance().parse(value);
        } catch (ParseException pe) {
            System.out.println(pe.getMessage());
            return 0;
        }
    }
}
