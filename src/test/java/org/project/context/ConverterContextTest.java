package org.project.context;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.entity.PhysicalUnit;

import static org.junit.jupiter.api.Assertions.*;


public class ConverterContextTest {
    ConverterContext converterContext;
    private static final String TEST_VELOCITY_NAME = "velocity";
    private static final String TEST_VELOCITY_BASIC_UNIT = "m/s";

    @BeforeEach
    public void init() {
        converterContext = new ConverterContext();
    }

    @Test
    public void shouldExceptionBeThrownWhenAddingExistingPhysicalQuantity() {
        Exception exception = assertThrows(Exception.class, () -> converterContext.addPhysicalQuantity("mass"));

        assertTrue(exception.getMessage().contains("Conversion for given quantity already exists!"));
    }

    @Test
    public void shouldAddNewPhysicalQuantity() {
        assertDoesNotThrow(() -> converterContext.addPhysicalQuantity(TEST_VELOCITY_NAME));

        Exception exception = assertThrows(Exception.class, () -> converterContext.addPhysicalQuantity(TEST_VELOCITY_NAME));
        assertTrue(exception.getMessage().contains("Conversion for given quantity already exists!"));
    }

    @Test
    public void shouldAddNewPhysicalUnit() {
        assertDoesNotThrow(() -> converterContext.addPhysicalQuantity(TEST_VELOCITY_NAME));
        assertDoesNotThrow(() -> converterContext.addUnit(TEST_VELOCITY_NAME, TEST_VELOCITY_BASIC_UNIT, 1.0));
        PhysicalUnit physicalUnit = assertDoesNotThrow(() -> converterContext.getPhysicalUnitBySymbol(TEST_VELOCITY_BASIC_UNIT));
        assertEquals(physicalUnit.physicalQuantity(), TEST_VELOCITY_NAME);
        assertEquals(physicalUnit.amountEqualToOneSIQuantity(), 1.0);
        assertEquals(physicalUnit.symbol(), TEST_VELOCITY_BASIC_UNIT);
    }

    @Test
    public void shouldThrowExceptionWhenAddingPhysicalUnitToQuantityThatDoesNotExist() {
        Exception exception = assertThrows(Exception.class,
                () -> converterContext.addUnit(TEST_VELOCITY_NAME, TEST_VELOCITY_BASIC_UNIT, 1.0));

        assertTrue(exception.getMessage().contains("Conversion for given type is not supported!"));
    }

    @Test
    public void shouldThrowExceptionWhenAddingPhysicalUnitWithSymbolThatAlreadyExists() {
        assertDoesNotThrow(() -> converterContext.addPhysicalQuantity(TEST_VELOCITY_NAME));
        Exception exception = assertThrows(Exception.class,
                () -> converterContext.addUnit(TEST_VELOCITY_NAME, "cm", 1.0));

        assertTrue(exception.getMessage().contains("Unit already exists in specified physicalQuantity."));
    }

    @Test
    public void shouldGetPhysicalUnitBySymbolIfSymbolExists() {
        PhysicalUnit physicalUnit = assertDoesNotThrow(() -> converterContext.getPhysicalUnitBySymbol("cm"));
        assertEquals(physicalUnit.physicalQuantity(), "length");
        assertEquals(physicalUnit.symbol(), "cm");
        assertEquals(physicalUnit.amountEqualToOneSIQuantity(), 100);
    }

    @Test
    public void shouldThrowExceptionWhenTryingToGetPhysicalUnitIfSymbolDoesNotExist() {
        Exception exception = assertThrows(Exception.class,
                () -> converterContext.getPhysicalUnitBySymbol("cm^2"));

        assertTrue(exception.getMessage().contains("Error: Unit with symbol:"));
        assertTrue(exception.getMessage().contains("does not exist."));
    }

    @Test
    public void shouldComparisonReturnTrueIfPhysicalQuantitiesOfTwoUnitsMatch() {
        PhysicalUnit physicalUnit1 = new PhysicalUnit(10000.0, "cm^2", "area");
        PhysicalUnit physicalUnit2 = new PhysicalUnit(1.0, "m^2", "area");
        boolean doesQuantitiesMatch = converterContext.doesPhysicalUnitsPhysicalQuantitiesMatch(physicalUnit1, physicalUnit2);
        assertTrue(doesQuantitiesMatch);
    }

    @Test
    public void shouldComparisonReturnFalseIfPhysicalQuantitiesOfTwoUnitsDoNotMatch() {
        PhysicalUnit physicalUnit1 = new PhysicalUnit(1.0, "m", "length");
        PhysicalUnit physicalUnit2 = new PhysicalUnit(1.0, "m^2", "area");
        boolean doesQuantitiesMatch = converterContext.doesPhysicalUnitsPhysicalQuantitiesMatch(physicalUnit1, physicalUnit2);
        assertFalse(doesQuantitiesMatch);
    }


}
