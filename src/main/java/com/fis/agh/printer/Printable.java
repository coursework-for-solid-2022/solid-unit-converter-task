package com.fis.agh.printer;

import com.fis.agh.domain.ConversionArguments;

public interface Printable {
    void print(Number number, ConversionArguments arguments);
}
