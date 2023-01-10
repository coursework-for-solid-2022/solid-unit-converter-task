package org.project.context;

import org.project.Const.ExceptionMessages;
import org.project.entity.PhysicalUnit;

import java.util.ArrayList;
import java.util.List;

import static org.project.Const.ExceptionMessages.*;

public class ConverterContext {
    private final List<String> availablePhysicalQuantities = new ArrayList<>();
    private final List<PhysicalUnit> availablePhysicalUnits = new ArrayList<>();

    //Predefined conversions and units have purpose of meeting starting requirements of project
    //Lack of enums causes use of raw strings, but ensures OCP is preserved
    public ConverterContext() {
        populateContextWithPredefinedPhysicalQuantities();
        populateContextWithPredefinedPhysicalUnits();
    }

    public void addPhysicalQuantity(String physicalQuantity) throws Exception {
        if (doesConversionForPhysicalQuantityExists(physicalQuantity)) {
            throw new Exception(ExceptionMessages.CANNOT_ADD_CONVERSION_CONVERSION_EXISTS);
        }
        availablePhysicalQuantities.add(physicalQuantity);
    }

    public void addUnit(String physicalQuantity, String symbol, Double amountEqualToOneSIQuantity) throws Exception {
        if (!doesConversionForPhysicalQuantityExists(physicalQuantity)) {
            throw new Exception(String.format(CANNOT_ADD_UNIT_CONVERSION_DOES_NOT_EXIST, symbol, physicalQuantity));
        }
        if (doesSymbolExists(symbol)) {
            throw new Exception(String.format(CANNOT_ADD_UNIT_UNIT_EXISTS, symbol, physicalQuantity));
        }
        availablePhysicalUnits.add(new PhysicalUnit(amountEqualToOneSIQuantity, symbol, physicalQuantity));
    }

    public PhysicalUnit getPhysicalUnitBySymbol(String symbol) throws Exception {
        if (!doesSymbolExists(symbol)) {
            throw new Exception(String.format(UNIT_DOES_NOT_EXIST, symbol));
        }
        return availablePhysicalUnits.stream().filter(x -> x.symbol().equals(symbol)).findFirst().get();
    }

    public boolean doesPhysicalUnitsPhysicalQuantitiesMatch(PhysicalUnit physicalUnit, PhysicalUnit physicalUnit2) {
        return physicalUnit.physicalQuantity().equals(physicalUnit2.physicalQuantity());
    }

    private boolean doesConversionForPhysicalQuantityExists(String physicalQuantity) {
        return availablePhysicalQuantities.contains(physicalQuantity);
    }

    private boolean doesSymbolExists(String symbol) {
        return availablePhysicalUnits.stream().anyMatch(x -> x.symbol().equals(symbol));
    }

    private void populateContextWithPredefinedPhysicalQuantities() {
        availablePhysicalQuantities.add("mass");
        availablePhysicalQuantities.add("length");
    }

    private void populateContextWithPredefinedPhysicalUnits() {
        availablePhysicalUnits.add(new PhysicalUnit(1.0, "kg", "mass"));
        availablePhysicalUnits.add(new PhysicalUnit(2.2046, "lb", "mass"));
        availablePhysicalUnits.add(new PhysicalUnit(100.0, "cm", "length"));
        availablePhysicalUnits.add(new PhysicalUnit(39.37, "in", "length"));
    }
}
