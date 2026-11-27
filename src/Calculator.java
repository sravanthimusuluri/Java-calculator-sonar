import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Calculator {
    private static final Logger LOGGER = Logger.getLogger(Calculator.class.getName());

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        try (Scanner scanner = new Scanner(System.in)) {
            LOGGER.info("Enter first number: ");
            double num1 = scanner.nextDouble();

            LOGGER.info("Enter operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);

            LOGGER.info("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result;
            switch (operator) {
                case '+' -> result = calc.add(num1, num2);
                case '-' -> result = calc.subtract(num1, num2);
                case '*' -> result = calc.multiply(num1, num2);
                case '/' -> result = calc.divide(num1, num2);
                default -> {
                    LOGGER.warning("Invalid operator entered.");
                    return;
                }
            }

            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info(String.format("Result: %.2f", result));
            }
        } catch (IllegalArgumentException e) {
            LOGGER.severe(e.getMessage());
        }
    }
}
