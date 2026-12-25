package track.projects;

public class Calculator {
    // Overloaded add() methods
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    public int multiply(int a, int b) {
        return a * b;
    }

    // Division
    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Demonstrating method overloading
        System.out.println("Add (2 ints)     : " + calc.add(10, 20));
        System.out.println("Add (3 ints)     : " + calc.add(10, 20, 30));
        System.out.println("Add (2 doubles)  : " + calc.add(5.5, 4.5));

        // Other operations
        System.out.println("Subtract         : " + calc.subtract(20, 8));
        System.out.println("Multiply         : " + calc.multiply(6, 7));
        System.out.println("Divide           : " + calc.divide(20, 4));
    }
}
