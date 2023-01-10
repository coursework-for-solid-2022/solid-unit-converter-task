package main.java.org.project;

public final class Measure {
    private int value;
    private String convertFrom;
    private String convertTo;

    Measure (int value, String convertFrom, String convertTo){
        this.value = value;
        this.convertFrom = convertFrom;
        this.convertTo = convertTo;
    }

    public int getValue(){
        return this.value;
    }

    public String getCurrentUnit(){
        return this.convertFrom;
    }

    public String getUnitToConvert(){
        return this.convertTo;
    }
}
