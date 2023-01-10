package com.fis.agh;

import com.fis.agh.converter.UnitConverter;
import com.fis.agh.domain.ConversionArguments;
import com.fis.agh.printer.CommandLinePrinter;
import com.fis.agh.printer.Printable;
import com.fis.agh.validator.ConversionArgumentsValidator;
import com.fis.agh.validator.ValidationResult;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CommandLineConverter {

    public static void main(String[] args) {
        String[] inputArguments = readUserInput();

        List<ValidationResult> validationResults = validate(inputArguments);
        if (isNotValid(validationResults)) {
            logErrorMessage(validationResults);
            return;
        }

        ConversionArguments arguments = buildConversionArguments(inputArguments);
        double result = convert(arguments);

        printResult(result, arguments);
    }

    private static String[] readUserInput() {
        Scanner scanner = new Scanner(System.in);
        String input = "";
        if (scanner.hasNext()) {
            input = scanner.nextLine();
        }
        return input.split(" ");
    }

    private static List<ValidationResult> validate(String[] inputArguments) {
        ConversionArgumentsValidator validator = new ConversionArgumentsValidator();
        return validator.validate(inputArguments);
    }

    private static double convert(ConversionArguments arguments) {
        UnitConverter converter = new UnitConverter(getBasicConversions());
        return converter.convert(arguments);
    }

    private static void printResult(double result, ConversionArguments arguments) {
        Printable printer = new CommandLinePrinter();
        printer.print(result, arguments);
    }

    private static ConversionArguments buildConversionArguments(String[] inputArguments) {
        Number valueToBeConverted = parseNumber(inputArguments[0]);
        return new ConversionArguments(valueToBeConverted, inputArguments);
    }

    private static boolean isNotValid(List<ValidationResult> validationResults) {
        return !validationResults.isEmpty();
    }

    private static void logErrorMessage(List<ValidationResult> validationResults) {
        String errorMessage = getErrorMessage(validationResults);
        System.out.println(errorMessage);
    }

    private static String getErrorMessage(List<ValidationResult> validationResults) {
        return validationResults.stream()
                .map(ValidationResult::getMessage)
                .collect(Collectors.joining());
    }

    private static Number parseNumber(String value) {
        try {
            return NumberFormat.getInstance().parse(value);
        } catch (ParseException pe) {
            System.out.println(pe.getMessage());
            return 0;
        }
    }

    private static Map<String, Double> getBasicConversions() {
        Map<String, Double> conversionTypeByRatio = new HashMap<>();
        conversionTypeByRatio.put("kg lb", 2.20462262);
        conversionTypeByRatio.put("lb kg", 0.45359237);
        conversionTypeByRatio.put("cm in", 0.393700787);
        conversionTypeByRatio.put("in cm", 2.54);
        return conversionTypeByRatio;
    }
}
