package src.test.org.converter;
import org.junit.Rule;
import org.junit.jupiter.api.Test;
import org.junit.rules.ExpectedException;
import src.main.org.converter.Main;
import src.main.org.converter.convertions.Converter;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final Converter converter = Main.initializeConverter();

    @Test
    void testTemperature() {
        var unit = converter.convert(10, "C", "F");
        assertEquals("50 F", unit.toString());
    }

    @Test
    void testVolume() {
        var unit = converter.convert(10, "l", "gal");
        assertEquals("2 gal", unit.toString());
    }

    @Test
    void testMass() {
        var unit = converter.convert(10, "kg", "lb");
        assertEquals("22 lb", unit.toString());
    }

    @Test
    void testLength() {
        var unit = converter.convert(10, "cm", "in");
        assertEquals("3 in", unit.toString());
    }

    @Test
    void testUnknownUnit() {
        Exception exception = assertThrows(NullPointerException.class, () -> {
            converter.convert(10, "C", "UnknownUnit");
        });
    }
}

