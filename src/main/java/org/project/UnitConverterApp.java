package main.java.org.project;

public class UnitConverterApp {

    InputValidator validator;
    InputParser parser;
    ConverterChooser converterChooser;

    UnitConverterApp(InputValidator validator, InputParser parser, ConverterChooser converterChooser){
        this.validator = validator;
        this.parser = parser;
        this.converterChooser = converterChooser;
    }
    public void makeConversion(String[] args) {
        if(validator.validate((args))){
            Measure measure = parser.parse(args);
            Convertable converter = converterChooser.choose(measure.getUnitToConvert());
            converter.convert(measure);
        }else{
            new MessagesPrinter().print("Wrong input was provided.");
        }
    }

    public static void main(String[] args) {
        UnitConverterApp unitConverter = new UnitConverterApp(new InputValidator(), new InputParser(), new ConverterChooser());
        unitConverter.makeConversion(args);
    }

}
