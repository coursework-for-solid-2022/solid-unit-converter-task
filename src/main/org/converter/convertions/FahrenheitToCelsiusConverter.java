package src.main.org.converter.convertions;

import src.main.org.converter.units.Celsius;
import src.main.org.converter.units.Unit;

public class FahrenheitToCelsiusConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {
        return new Celsius((int) ((valueToBeConverted - 32) * 0.5556));
    }
}
