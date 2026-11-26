
package calculator;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } 
        else if (number < 0) {
            return false;
        }
        else if (number > 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("SIMPLE CALCULATOR");

        System.out.println("Addition: " + calc.add(10, 5));

        System.out.println("Subtraction: " + calc.subtract(10, 5));

        System.out.println("Multiplication: " + calc.multiply(10, 5));

        System.out.println("Division: " + calc.divide(10, 5));

        System.out.println("Is Positive: " + calc.isPositive(10));
    }
}
