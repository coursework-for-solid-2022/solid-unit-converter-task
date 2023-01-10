package org.project.Const;

public class ExceptionMessages {
    public static final String CANNOT_CONVERT_DIFFERENT_QUANTITIES =  "Error: cannot convert unit of symbol: %s of type: %s to unit of type: %s ";
    public static final String UNIT_DOES_NOT_EXIST = "Error: Unit with symbol: %s does not exist.";
    public static final String CANNOT_ADD_CONVERSION_CONVERSION_EXISTS = "Error: Cannot add conversion of physicalQuantity. Conversion for given quantity already exists!";
    public static final String CANNOT_ADD_UNIT_CONVERSION_DOES_NOT_EXIST = "Error: Cannot add unit: %s to conversion: %s. Conversion for given type is not supported!";
    public static final String CANNOT_ADD_UNIT_UNIT_EXISTS = "Error: Cannot add unit: %s to physicalQuantity: %s. Unit already exists in specified physicalQuantity.";
    public static final String INVALID_NUMBER_OF_ARGUMENTS = "Program should have exactly 3 arguments.";
    public static final String INVALID_FIRST_ARGUMENT = "Invalid first argument (should be of type Integer).";

}
