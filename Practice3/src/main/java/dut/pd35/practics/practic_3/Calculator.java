package dut.pd35.practics.practic_3;

public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        checkNumber(a);
        checkNumber(b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        checkNumber(a);
        checkNumber(b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        checkNumber(a);
        checkNumber(b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        checkNumber(a);
        checkNumber(b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        checkNumber(a);
        if (a < 0) {
            throw new InvalidInputException("Не можна взяти квадратний корінь з від'ємного числа: " + a);
        }
        return Math.sqrt(a);
    }

    private void checkNumber(double number) throws InvalidInputException {
        if (Double.isNaN(number) || Double.isInfinite(number)) {
            throw new InvalidInputException("Некоректне число: " + number);
        }
    }
}
