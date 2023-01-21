package org.patryk.converter.comandline;

import org.junit.jupiter.api.Test;
import org.patryk.converter.exception.FirstArgumentNotNumberException;
import org.patryk.converter.exception.InvalidFormatOfArgumentsException;
import org.patryk.converter.exception.InvalidNumberOfArgumentsException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CommandLineParserTest {
    private final CommandLineParser parser = new CommandLineParser();

    @Test
    public void parseInputArguments_when_numberOfArgumentsLessThan3_shouldThrowException() {
        InvalidNumberOfArgumentsException exception = assertThrows(InvalidNumberOfArgumentsException.class,
                () -> parser.parse(new String[]{"1", "2"}));
        assertThat(exception.getMessage()).isEqualTo(String.format("Required 3 arguments but found: %d", 2));
    }

    @Test
    public void parseInputArguments_when_numberOfArgumentsMoreThan3_shouldThrowException() {
        InvalidNumberOfArgumentsException exception = assertThrows(InvalidNumberOfArgumentsException.class,
                () -> parser.parse(new String[]{"3", "99", "1", "2"}));
        assertThat(exception.getMessage()).isEqualTo(String.format("Required 3 arguments but found: %d", 4));
    }

    @Test
    public void parseInputArguments_when_conversionValueNotNumber_shouldThrowException() {
        FirstArgumentNotNumberException exception = assertThrows(FirstArgumentNotNumberException.class,
                () -> parser.parse(new String[]{"notNumber", "2", "3"}));
        assertThat(exception.getMessage()).contains("First argument not number = notNumber");
    }

    @Test
    public void parseInputArguments_when_conversionUnitsNotValidString_shouldThrowException() {
        InvalidFormatOfArgumentsException exception = assertThrows(InvalidFormatOfArgumentsException.class,
                () -> parser.parse(new String[]{"1", "cm333", "3"}));
        assertThat(exception.getMessage()).contains("Required format: (<number> <string> <string>)");
    }

    @Test
    public void shouldParseCorrectlyWhenNumberOfArgumentsIsCorrectAndFirstArgumentIsInteger() {
        // given
        InputArguments expected = new InputArguments(1, "cm", "in");
        // when
        InputArguments inputArguments = parser.parse(new String[]{"1", "cm", "in"});
        // then
        assertThat(inputArguments).isEqualTo(expected);
    }
}