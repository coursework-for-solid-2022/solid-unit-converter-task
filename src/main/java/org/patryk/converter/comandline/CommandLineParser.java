package org.patryk.converter.comandline;

import org.patryk.converter.exception.FirstArgumentNotNumberException;
import org.patryk.converter.exception.InvalidFormatOfArgumentsException;
import org.patryk.converter.exception.InvalidNumberOfArgumentsException;

import java.util.List;

/**
 * Class responsible for validate arguments and parse them to designed format
 */
public class CommandLineParser {
    private static final String CHARACTER_INPUT_REGEX = "[a-zA-Z]+";
    private static final String NUMERIC_INPUT_REGEX = ".*\\d.*";

    public InputArguments parse(String[] args) {
        validateLengthOfArguments(args);
        double value = parseNumericArgument(args);
        List<String> unitArguments = parseUnitArguments(args);

        return new InputArguments(value, unitArguments.get(0), unitArguments.get(1));
    }

    private void validateLengthOfArguments(String[] args) {
        if (args.length != 3) {
            throw new InvalidNumberOfArgumentsException(args.length);
        }
    }

    private double parseNumericArgument(String[] args) {
        String firstArgument = args[0];
        if (!firstArgument.matches(NUMERIC_INPUT_REGEX)) {
            throw new FirstArgumentNotNumberException(firstArgument);
        }
        try {
            return Double.parseDouble(firstArgument);
        } catch (NumberFormatException e) {
            throw new FirstArgumentNotNumberException(firstArgument, e);
        }
    }

    private List<String> parseUnitArguments(String[] args) {
        String secondArgument = args[1];
        String thirdArgument = args[2];
        if (secondArgument.matches(CHARACTER_INPUT_REGEX) && thirdArgument.matches(CHARACTER_INPUT_REGEX)) {
            return List.of(secondArgument, thirdArgument);
        }
        throw new InvalidFormatOfArgumentsException(
                String.format("Unit arguments not valid {%s, %s}", secondArgument, thirdArgument));
    }

}
