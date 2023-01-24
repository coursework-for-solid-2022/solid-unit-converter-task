package org.patryk;

import org.patryk.converter.comandline.CommandLineParser;
import org.patryk.converter.comandline.InputArguments;
import org.patryk.converter.comandline.UnitConversionService;
import org.patryk.converter.domain.UnitRegistry;

public class App {
    public static void main(String[] args) {
        //initialize context
        CommandLineParser commandLineParser = new CommandLineParser();
        UnitRegistry unitRegistry = new UnitRegistry();
        UnitConversionService unitConversionService = new UnitConversionService(unitRegistry);

        //parse and validate arguments
        InputArguments inputArguments = commandLineParser.parse(args);
        double result = unitConversionService.convert(inputArguments);
        System.out.println(result);
    }
}
