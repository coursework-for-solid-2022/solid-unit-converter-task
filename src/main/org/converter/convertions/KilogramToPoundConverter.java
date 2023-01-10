package src.main.org.converter.convertions;

import src.main.org.converter.units.Pound;
import src.main.org.converter.units.Unit;

public class KilogramToPoundConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Pound((int) (valueToBeConverted * 2.2046));
    }
}

