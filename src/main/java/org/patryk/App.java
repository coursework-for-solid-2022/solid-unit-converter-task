package org.patryk;

import org.patryk.converter.factory.UnitFactory;
import org.patryk.converter.logic.ConversionService;
import org.patryk.converter.logic.UnitConverter;
import org.patryk.converter.unit.Unit;
import org.patryk.converter.unit.UnitRegistry;

public class App {
    public static void main(String[] args) {
        UnitRegistry unitRegistry = new UnitRegistry();
        UnitConverter unitConverter = new UnitConverter();
        ConversionService conversionService = new ConversionService(unitRegistry, unitConverter);

        // here we can easily add new units
        initLengthUnits(unitRegistry);
        initWeightUnits(unitRegistry);

        if (args.length != 3) {
            System.out.println("Wrong usage, try: java App <value> <unit_to_be_converted> <unit_after_convertion>");
            return;
        }

        try {
            double value = Double.parseDouble(args[0]);
            String fromUnitName = args[1];
            String toUnitName = args[2];

            double result = conversionService.convert(value, fromUnitName, toUnitName);

            System.out.println(result);
        } catch (NumberFormatException ex) {
            System.out.println("Invalid value: " + args[0]);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void initLengthUnits(UnitRegistry unitRegistry) {
        UnitFactory unitFactory = new UnitFactory(unitRegistry);

        unitFactory.createUnit("cm", "m", 0.01, Unit::new);
        unitFactory.createUnit("cm", "cm", 1, Unit::new);
        unitFactory.createUnit("cm", "in", 0.3937, Unit::new);
        unitFactory.createUnit("cm", "ft", 0.03281, Unit::new);

        unitFactory.createUnit("m", "m", 1.0, Unit::new);
        unitFactory.createUnit("m", "cm", 0.01, Unit::new);
        unitFactory.createUnit("m", "in", 39.37, Unit::new);
        unitFactory.createUnit("m", "ft", 3.281, Unit::new);

        unitFactory.createUnit("in", "m", 0.0254, Unit::new);
        unitFactory.createUnit("in", "cm", 2.54, Unit::new);
        unitFactory.createUnit("in", "in", 1, Unit::new);
        unitFactory.createUnit("in", "ft", 0.08333, Unit::new);

        unitFactory.createUnit("ft", "m", 0.3048, Unit::new);
        unitFactory.createUnit("ft", "cm", 30.48, Unit::new);
        unitFactory.createUnit("ft", "in", 12, Unit::new);
        unitFactory.createUnit("ft", "ft", 1, Unit::new);
    }

    private static void initWeightUnits(UnitRegistry unitRegistry) {
        UnitFactory unitFactory = new UnitFactory(unitRegistry);

        unitFactory.createUnit("g", "g", 1, Unit::new);
        unitFactory.createUnit("g", "kg", 0.001, Unit::new);
        unitFactory.createUnit("g", "oz", 0.03527396, Unit::new);
        unitFactory.createUnit("g", "lb", 0.002204623, Unit::new);

        unitFactory.createUnit("kg", "g", 1000, Unit::new);
        unitFactory.createUnit("kg", "kg", 1, Unit::new);
        unitFactory.createUnit("kg", "oz", 35.27396, Unit::new);
        unitFactory.createUnit("kg", "lb", 2.204623, Unit::new);

        unitFactory.createUnit("oz", "g", 28.35, Unit::new);
        unitFactory.createUnit("oz", "kg", 0.0283495, Unit::new);
        unitFactory.createUnit("oz", "oz", 1, Unit::new);
        unitFactory.createUnit("oz", "lb", 0.0625, Unit::new);

        unitFactory.createUnit("lb", "g", 453.6, Unit::new);
        unitFactory.createUnit("lb", "kg", 0.453592, Unit::new);
        unitFactory.createUnit("lb", "oz", 16, Unit::new);
        unitFactory.createUnit("lb", "lb", 1, Unit::new);
    }
}
