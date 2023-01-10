package org.project.converter;

import org.project.Const.ExceptionMessages;
import org.project.context.ConverterContext;
import org.project.entity.PhysicalUnit;
import org.project.entity.UnitConversionDetails;

//Thought about extracting interface with function "convert"
//but could not come up with any sensible reason to do so in this program
public class UnitConverter {
    private final ConverterContext converterContext;

    public UnitConverter(ConverterContext converterContext) {
        this.converterContext = converterContext;
    }

    public Double convert(UnitConversionDetails unitConversionDetails) throws Exception {
        String fromUnitSymbol = unitConversionDetails.fromUnit();
        String toUnitSymbol = unitConversionDetails.toUnit();
        int amount = unitConversionDetails.amountToConvert();

        PhysicalUnit physicalUnit1 = converterContext.getPhysicalUnitBySymbol(fromUnitSymbol);
        PhysicalUnit physicalUnit2 = converterContext.getPhysicalUnitBySymbol(toUnitSymbol);

        checkIfConversionIsPossible(physicalUnit1, physicalUnit2);

        return physicalUnit2.amountEqualToOneSIQuantity() * amount / physicalUnit1.amountEqualToOneSIQuantity();
    }

    private void checkIfConversionIsPossible(PhysicalUnit physicalUnit1, PhysicalUnit physicalUnit2) throws Exception {
        if (!converterContext.doesPhysicalUnitsPhysicalQuantitiesMatch(physicalUnit1, physicalUnit2)) {
            throw new Exception(
                    String.format(ExceptionMessages.CANNOT_CONVERT_DIFFERENT_QUANTITIES,
                            physicalUnit1.symbol(),
                            physicalUnit1.physicalQuantity(),
                            physicalUnit2.physicalQuantity()
                    ));
        }
    }

}
