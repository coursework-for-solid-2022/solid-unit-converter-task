package src.main.org.converter.convertions;

import src.main.org.converter.units.Fahrenheit;
import src.main.org.converter.units.Unit;

public class CelsiusToFahrenheitConverter implements Convertable {

    public Unit convertUnit(Integer valueToBeConverted) {

        return new Fahrenheit((int) (valueToBeConverted * 1.8 + 32));
    }
}
