package org.project.parser;

import org.project.entity.UnitConversionDetails;

import static org.project.Const.ExceptionMessages.INVALID_FIRST_ARGUMENT;
import static org.project.Const.ExceptionMessages.INVALID_NUMBER_OF_ARGUMENTS;

public class CommandLineArgumentsParser {
    public static UnitConversionDetails parse(String[] args) throws Exception {
        checkNumberOfArguments(args);
        int arg0 = parseStringToInt(args[0]);
        return new UnitConversionDetails(arg0, args[1], args[2]);
    }

    private static void checkNumberOfArguments(String[] args) throws Exception {
        if (args.length != 3) {
            throw new Exception(INVALID_NUMBER_OF_ARGUMENTS);
        }
    }

    private static int parseStringToInt(String toParse) throws Exception {
        try {
            return Integer.parseInt(toParse);
        } catch (Exception e) {
            throw new Exception(INVALID_FIRST_ARGUMENT);
        }
    }
}
