import java.util.Scanner;

public class TemperatureConverter {
    static double toFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    static double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose: ");
        int choice = input.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = input.nextDouble();

        if (choice == 1) {
            System.out.println("Result: " + toFahrenheit(temperature) + " F");
        } else if (choice == 2) {
            System.out.println("Result: " + toCelsius(temperature) + " C");
        } else {
            System.out.println("Invalid choice");
        }
        input.close();
    }
}
