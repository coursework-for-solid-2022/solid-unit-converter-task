package main.java.org.project;

import java.util.HashMap;

public final class ConverterChooser {

    private HashMap<String, Convertable> conversionsMap;

    ConverterChooser() {
        HashMap<String, Double> lengthUnits = new HashMap<String, Double>();
        lengthUnits.put("cm", 0.01);
        lengthUnits.put("in", 0.03937007874);
        Convertable lengthConverter = new Converter(lengthUnits);

        HashMap<String, Double> weightUnits = new HashMap<String, Double>();
        weightUnits.put("kg", 1.0);
        weightUnits.put("lb", 0.45359237);
        Convertable weightConverter = new Converter(weightUnits);

        conversionsMap = new HashMap<String, Convertable>();
        conversionsMap.put("kg", weightConverter);
        conversionsMap.put("lb", weightConverter);
        conversionsMap.put("cm", lengthConverter);
        conversionsMap.put("in", lengthConverter);
    }

    public Convertable choose(String unit){
        if (conversionsMap.get(unit) != null) {
            return conversionsMap.get(unit);
        }
        return new Converter(new HashMap<String, Double>());
    }

}
