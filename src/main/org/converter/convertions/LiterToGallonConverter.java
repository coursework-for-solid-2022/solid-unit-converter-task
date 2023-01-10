package src.main.org.converter.convertions;

import src.main.org.converter.units.Gallon;
import src.main.org.converter.units.Unit;

public class LiterToGallonConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Gallon((int) (valueToBeConverted * 0.264));
    }
}
