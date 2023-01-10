package src.main.org.converter.convertions;

import src.main.org.converter.units.Kilogram;
import src.main.org.converter.units.Unit;

public class PoundToKilogramConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Kilogram((int) (valueToBeConverted / 2.2046));
    }
}

