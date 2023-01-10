package com.fis.agh.printer;

import com.fis.agh.domain.ConversionArguments;

public class CommandLinePrinter implements Printable {
    @Override
    public void print(Number number, ConversionArguments arguments) {
        String result = number + " " + arguments.getAfterConversionUnit();
        System.out.println(result);
    }
}
