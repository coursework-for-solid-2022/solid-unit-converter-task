package main.java.org.project;

import java.util.ArrayList;
import java.util.List;

public final class InputValidator{

    List<Validatable> validators = new ArrayList<>();
    boolean validationResult = true;

    public InputValidator(){
        validators.add(new InputLengthValidator());
        validators.add(new InputTypeValidator());
    }

    public boolean validate(String[] input){
        checkValidators(input);
        return validationResult;
    }

    private void checkValidators(String[] input){
        for(Validatable validator: validators){
            validationResult = validationResult && validator.validate(input);
        }
    }
}
