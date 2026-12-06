import java.util.Scanner;

public class CalculatorUsingFunctions {
    static double add(double a, double b) { return a + b; }
    static double subtract(double a, double b) { return a - b; }
    static double multiply(double a, double b) { return a * b; }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.print("Enter choice: ");
        int choice = input.nextInt();

        System.out.print("Enter two numbers: ");
        double a = input.nextDouble();
        double b = input.nextDouble();

        switch (choice) {
            case 1: System.out.println("Result: " + add(a, b)); break;
            case 2: System.out.println("Result: " + subtract(a, b)); break;
            case 3: System.out.println("Result: " + multiply(a, b)); break;
            default: System.out.println("Invalid choice");
        }
        input.close();
    }
}
