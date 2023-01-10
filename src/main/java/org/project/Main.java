package org.project;


import org.project.context.ConverterContext;
import org.project.converter.UnitConverter;
import org.project.entity.UnitConversionDetails;
import org.project.parser.CommandLineArgumentsParser;

//I've been reading about Enums breaking OCP because they are not extensible and require modifying to add new functionality.
//Since we want to be able to add conversions for new physical quantities and new units to our converter, I came up with an idea for
//ConverterContext class, which purpose is to hold lists of all available conversions, units and getting info about them.
//This context has some predefined values in it and after creation user is able to add new physical quantities conversions
//and unit types to those lists. Then, ConverterContext must be passed to our UnitConverter class,
//which will be able to convert any units present in ConverterContext.

//This solution has two main advantages from my point of view:
//1: OCP is not violated - program is easily extensible with new types
//2: User can freely add conversions for new quantities and units EVEN at runtime (in case it would be a part of a bigger app i.e. server app)
//by using methods addUnit and addPhysicalQuantity of ConverterContext.

public class Main {
    public static void main(String[] args){
        try {
            UnitConversionDetails unitConversionDetails = CommandLineArgumentsParser.parse(args);

            ConverterContext converterContext = new ConverterContext();
            UnitConverter unitConverter = new UnitConverter(converterContext);

            Double result = unitConverter.convert(unitConversionDetails);

            System.out.printf("Result: %s%n",result);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}