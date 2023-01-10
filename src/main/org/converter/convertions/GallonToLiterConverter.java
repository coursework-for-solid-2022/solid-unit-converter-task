package src.main.org.converter.convertions;

import src.main.org.converter.units.Liter;
import src.main.org.converter.units.Unit;

public class GallonToLiterConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Liter((int) (valueToBeConverted / 0.264));
    }
}
