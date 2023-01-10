package main.java.org.project;

public final class InputTypeValidator implements  Validatable {
    public boolean validate(String[] input) {
        try {
            Integer.parseInt(input[0]);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }
}
