package main.java.org.project;

public final class InputParser {
    public Measure parse (String[] input){
        int value = parseValue(input[0]);
        return new Measure(value, input[1], input[2]);
    }

    private int parseValue(String arg) {
        return Integer.parseInt(arg);
    }
}
