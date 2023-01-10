package main.java.org.project;

public final class InputLengthValidator implements Validatable{
    public boolean validate(String[] input) {
        return input.length == 3;
    }
}
