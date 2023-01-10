package src.main.org.converter.convertions;

import src.main.org.converter.units.Inch;
import src.main.org.converter.units.Unit;

public class CentimeterToInchConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Inch((int) (valueToBeConverted * 0.3937));
    }
}

