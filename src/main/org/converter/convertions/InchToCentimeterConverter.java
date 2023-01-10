package src.main.org.converter.convertions;

import src.main.org.converter.units.Centimeter;
import src.main.org.converter.units.Unit;

public class InchToCentimeterConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Centimeter((int) (valueToBeConverted / 0.3937));
    }
}

