package dut.pd35.practics.practic_3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @Test
    void testParseCorrectNumber() throws InvalidInputException {
        assertEquals(2.5, Main.parseNumber("2.5"));
        assertEquals(-7.0, Main.parseNumber("-7"));
    }

    @Test
    void testParseTextInsteadOfNumber() {
        assertThrows(InvalidInputException.class, () -> Main.parseNumber("abc"));
        assertThrows(InvalidInputException.class, () -> Main.parseNumber(""));
    }

    @Test
    void testCalculate() throws InvalidInputException {
        assertEquals(12.0, Main.calculate(10, 2, "+"));
        assertEquals(8.0, Main.calculate(10, 2, "-"));
        assertEquals(20.0, Main.calculate(10, 2, "*"));
        assertEquals(5.0, Main.calculate(10, 2, "/"));
        assertEquals(4.0, Main.calculate(16, 0, "sqrt"));
    }

    @Test
    void testUnknownOperation() {
        assertThrows(InvalidInputException.class, () -> Main.calculate(1, 2, "%"));
    }
}
