package com.fis.agh.validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ConversionArgumentsValidator {
    private final List<InputValidator> validators;

    public ConversionArgumentsValidator() {
        this.validators = List.of(
                new InputLengthValidator(),
                new InputNumberValidator(),
                new InputUnitsValidator());
    }

    public ConversionArgumentsValidator(List<InputValidator> validators) {
        this.validators = validators;
    }

    public List<ValidationResult> validate(String... input) {
        return validators.stream()
                .map(validator -> validator.validate(input))
                .map(ValidationResults::getMessages)
                .flatMap(List::stream)
                .toList();
    }
}

class InputLengthValidator implements InputValidator {
    public ValidationResults validate(String... input) {
        if (input.length != 3) {
            return new ValidationResults("Invalid number of arguments - expect 3 arguments!");
        }
        return new ValidationResults();
    }
}

class InputNumberValidator implements InputValidator {
    private static final String ONLY_DIGITS_PATTERN = "[0-9]+";

    public ValidationResults validate(String... input) {
        String number = input[0];
        if (!isInteger(number)) {
            return new ValidationResults("Invalid argument - first argument must be an integer!");
        }
        return new ValidationResults();
    }

    private boolean isInteger(String number) {
        return Optional.of(number)
                .filter(argument -> !argument.isEmpty())
                .filter(this::containsOnlyDigits)
                .map(Integer::parseInt)
                .isPresent();
    }

    private boolean containsOnlyDigits(String argument) {
        return argument.matches(ONLY_DIGITS_PATTERN);
    }
}

class InputUnitsValidator implements InputValidator {
    private static final String ONLY_LETTERS_PATTERN = "[a-zA-Z]+";

    public ValidationResults validate(String... input) {
        if (isNotPairOfUnits(input)) {
            return new ValidationResults("Invalid arguments - could not find two units!");
        }
        return new ValidationResults();
    }

    private boolean isNotPairOfUnits(String... input) {
        List<String> units = getUnits(input);
        return units.size() != 2;
    }

    private List<String> getUnits(String... input) {
        return Arrays.stream(input)
                .filter(argument -> !argument.isEmpty())
                .filter(this::containsOnlyLetters)
                .toList();
    }

    private boolean containsOnlyLetters(String argument) {
        return argument.matches(ONLY_LETTERS_PATTERN);
    }
}

class ValidationResults {
    private final List<ValidationResult> messages;

    public ValidationResults() {
        this.messages = new ArrayList<>();
    }

    public ValidationResults(String... messages) {
        this.messages = Arrays.stream(messages)
                .map(ValidationResult::new)
                .toList();
    }

    public List<ValidationResult> getMessages() {
        return messages;
    }
}
