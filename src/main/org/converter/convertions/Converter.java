package src.main.org.converter.convertions;

import src.main.org.converter.units.Unit;

import java.util.HashMap;
import java.util.Map;

public class Converter {
    private final Map<String, Convertable> conversions;

    public Converter() {
        this.conversions = new HashMap<>();
    }

    String buildConversionKey(String inputUnit, String outputUnit){
        return inputUnit + "->" + outputUnit;
    }

    public void addConversion(String inputUnit, String outputUnit, Convertable convertable){
        this.conversions.put(this.buildConversionKey(inputUnit, outputUnit), convertable);
    }

    public Unit convert(Integer value, String baseUnit, String outputUnit){
        return this.conversions.get(this.buildConversionKey(baseUnit, outputUnit)).convertUnit(value);
    }
}
