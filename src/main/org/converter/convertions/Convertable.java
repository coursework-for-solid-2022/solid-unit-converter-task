package src.main.org.converter.convertions;

import src.main.org.converter.units.Unit;

public interface Convertable {

    Unit convertUnit(Integer valueToBeConverted);
}
