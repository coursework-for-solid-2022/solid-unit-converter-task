package main.java.org.project;

import java.util.HashMap;

public final class Converter implements Convertable{

    private HashMap<String, Double> units = new HashMap<>();
    private  MessagesPrinter messagesPrinter;
    Converter(HashMap<String, Double> units) {
        this.units.putAll(units);
        this.messagesPrinter = new MessagesPrinter();
    }
    public void convert(Measure measure){
        if (bothUnitsExistInHashMap(measure.getCurrentUnit(), measure.getUnitToConvert())) {
            printConversionResult(measure);
        } else{
            printUnsupportedConversionMessage(measure);
        }
    }

    private void printConversionResult(Measure measure){
        messagesPrinter.print(measure.getValue() + " " + measure.getCurrentUnit() + " = " + calculateConversion(measure) + " " + measure.getUnitToConvert());
    }

    private void printUnsupportedConversionMessage(Measure measure){
        messagesPrinter.print("Conversion from " + measure.getCurrentUnit() + " to " + measure.getUnitToConvert() + "is not supported");
    }

    private double calculateConversion(Measure measure){
        return measure.getValue() * units.get(measure.getCurrentUnit()) / units.get(measure.getUnitToConvert());
    }
    private boolean bothUnitsExistInHashMap(String baseUnit, String resultUnit){
        return units.get(baseUnit) != null && units.get(resultUnit) != null;
    }
}
