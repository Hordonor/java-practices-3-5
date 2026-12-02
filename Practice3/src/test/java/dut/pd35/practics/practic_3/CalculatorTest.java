package dut.pd35.practics.practic_3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() throws InvalidInputException {
        assertEquals(5.0, calculator.add(2, 3));
    }

    @Test
    void testSubtract() throws InvalidInputException {
        assertEquals(-1.0, calculator.subtract(2, 3));
    }

    @Test
    void testMultiply() throws InvalidInputException {
        assertEquals(6.0, calculator.multiply(2, 3));
    }

    @Test
    void testDivide() throws InvalidInputException {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void testSqrt() throws InvalidInputException {
        assertEquals(3.0, calculator.sqrt(9));
        assertEquals(0.0, calculator.sqrt(0));
    }

    @Test
    void testDivideByZero() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calculator.divide(5, 0));
        assertEquals("Ділення на нуль неможливе", e.getMessage());
    }

    @Test
    void testSqrtOfNegativeNumber() {
        assertThrows(InvalidInputException.class, () -> calculator.sqrt(-4));
    }

    @Test
    void testInvalidParameters() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1));
        assertThrows(InvalidInputException.class, () -> calculator.subtract(1, Double.NaN));
        assertThrows(InvalidInputException.class, () -> calculator.multiply(Double.POSITIVE_INFINITY, 1));
        assertThrows(InvalidInputException.class, () -> calculator.divide(1, Double.NEGATIVE_INFINITY));
    }
}
