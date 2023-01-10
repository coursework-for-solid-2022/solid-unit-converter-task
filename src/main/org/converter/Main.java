package src.main.org.converter;

import src.main.org.converter.convertions.*;
import src.main.org.converter.units.Unit;

public class Main {
    public static Converter initializeConverter(){
        Converter converter = new Converter();

        converter.addConversion("C", "F", new CelsiusToFahrenheitConverter());
        converter.addConversion("F", "C", new FahrenheitToCelsiusConverter());

        converter.addConversion("kg", "lb", new KilogramToPoundConverter());
        converter.addConversion("lb", "kg", new PoundToKilogramConverter());

        converter.addConversion("cm", "in", new CentimeterToInchConverter());
        converter.addConversion("in", "cm", new InchToCentimeterConverter());

        converter.addConversion("l", "gal", new LiterToGallonConverter());
        converter.addConversion("gal", "l", new GallonToLiterConverter());

        return converter;
    }

    public static void main(String[] args) {
        Converter converter = initializeConverter();
        if (args.length != 3) {
            System.out.println("Wrong number of arguments, please try: <value> <unit_to_be_converted> <unit_after_convertion>");
        } else {
            try {
                Integer value = Integer.parseInt(args[0]);
                String inputUnit = args[1];
                String outputUnit = args[2];

                Unit result = converter.convert(value, inputUnit, outputUnit);
                System.out.println(result);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input value: " + args[0]);
            } catch (NullPointerException exception) {
                System.out.println("Cannot convert unknown unit.");
            }
        }

        /*
        System.out.println(converter.convert(10, "C", "F"));
        System.out.println(converter.convert(50, "F", "C"));

        System.out.println(converter.convert(10, "kg", "lb"));
        System.out.println(converter.convert(40, "lb", "kg"));

        System.out.println(converter.convert(10, "cm", "in"));
        System.out.println(converter.convert(50, "in", "cm"));

        System.out.println(converter.convert(10, "l", "gal"));
        System.out.println(converter.convert(50, "gal", "l"));
         */
    }
}
