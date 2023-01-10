package com.fis.agh.validator;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;
import java.util.stream.Collectors;

public class ConversionArgumentsValidatorTest {
    private final ConversionArgumentsValidator validator = new ConversionArgumentsValidator();

    @Test
    public void shouldBeValidInput() {
        String[] givenValidInput = new String[]{"1", "kg", "lb"};

        List<ValidationResult> validationResults = validator.validate(givenValidInput);
        String validationMessage = getValidationMessage(validationResults);

        Assert.assertTrue(validationResults.isEmpty());
        Assert.assertTrue(validationMessage.isEmpty());
    }

    @Test
    public void shouldReturnValidationResultWithInvalidNumberOfArgumentsMessage() {
        String[] givenInputWithoutNumber = new String[]{"1", "kg", "lb", "cm"};

        List<ValidationResult> validationResults = validator.validate(givenInputWithoutNumber);
        String validationMessage = getValidationMessage(validationResults);

        Assert.assertEquals(2, validationResults.size());
        Assert.assertTrue(validationMessage.contains("Invalid number of arguments - expect 3 arguments!"));
    }

    @Test
    public void shouldReturnValidationResultWithNoNumberAtFirstPlaceMessage() {
        String[] givenInputWithNumberAtTheSecondPosition = new String[]{"kg", "1", "lb"};

        List<ValidationResult> validationResults = validator.validate(givenInputWithNumberAtTheSecondPosition);
        String validationMessage = getValidationMessage(validationResults);

        Assert.assertEquals(1, validationResults.size());
        Assert.assertEquals("Invalid argument - first argument must be an integer!", validationMessage);
    }

    @Test
    public void shouldReturnValidationResultWithWrongUnitsMessage() {
        String[] givenInputWithTwoNumbers = new String[]{"12", "  ", "lb"};

        List<ValidationResult> validationResults = validator.validate(givenInputWithTwoNumbers);
        String validationMessage = getValidationMessage(validationResults);

        Assert.assertEquals(1, validationResults.size());
        Assert.assertEquals("Invalid arguments - could not find two units!", validationMessage);
    }

    private String getValidationMessage(List<ValidationResult> validationResults) {
        return validationResults.stream()
                .map(ValidationResult::getMessage)
                .collect(Collectors.joining("\n"));
    }
}
