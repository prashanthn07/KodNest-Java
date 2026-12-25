package Projects;

public class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Sum of 2 numbers: " + c.add(10, 20));
        System.out.println("Sum of 3 numbers: " + c.add(10, 20, 30));
        System.out.println("Sum of double numbers: " + c.add(10.5, 20.5));
    }
}
