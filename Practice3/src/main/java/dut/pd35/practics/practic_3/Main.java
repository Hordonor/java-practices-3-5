package dut.pd35.practics.practic_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Введіть перше число:");
            double a = parseNumber(scanner.nextLine());

            System.out.println("Введіть друге число:");
            double b = parseNumber(scanner.nextLine());

            System.out.println("Введіть операцію (+, -, *, /, sqrt - корінь з першого числа):");
            String operation = scanner.nextLine();

            System.out.println("Результат: " + calculate(a, b, operation));
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка вводу: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено");
        }
    }

    static double parseNumber(String text) throws InvalidInputException {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("\"" + text + "\" не є числом");
        }
    }

    static double calculate(double a, double b, String operation) throws InvalidInputException {
        Calculator calculator = new Calculator();
        switch (operation) {
            case "+":
                return calculator.add(a, b);
            case "-":
                return calculator.subtract(a, b);
            case "*":
                return calculator.multiply(a, b);
            case "/":
                return calculator.divide(a, b);
            case "sqrt":
                return calculator.sqrt(a);
            default:
                throw new InvalidInputException("Невідома операція: " + operation);
        }
    }
}
