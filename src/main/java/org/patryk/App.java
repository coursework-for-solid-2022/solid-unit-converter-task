package org.patryk;

import org.patryk.converter.logic.UnitConverter;
import org.patryk.converter.unit.LengthUnit;
import org.patryk.converter.unit.UnitFactory;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        // lenghUnits store predefined units
        // it's possible to add new lenght units using addUnit() method
//        LenghtUnitContainer lenghtUnits = new LenghtUnitContainer();

        UnitConverter unitConverter = new UnitConverter();
        UnitFactory factory = new UnitFactory(unitConverter);

        LengthUnit meter = factory.createUnit(LengthUnit.class, "meter", 1.0, LengthUnit::new);
        LengthUnit inch = factory.createUnit(LengthUnit.class, "inch", 0.0254, LengthUnit::new);
        LengthUnit foot = factory.createUnit(LengthUnit.class, "foot", 0.3048, LengthUnit::new);


        double fromInchToCm = unitConverter.convert(1.0, inch, meter);
//
        System.out.printf(String.valueOf(fromInchToCm));
    }
}
