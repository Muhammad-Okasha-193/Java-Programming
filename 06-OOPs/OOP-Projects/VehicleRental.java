import java.util.Scanner;

class RentalVehicle {
    private String model;
    private double dailyRate;

    RentalVehicle(String model, double dailyRate) {
        this.model = model;
        this.dailyRate = dailyRate;
    }

    double calculateCost(int days) { return dailyRate * days; }

    void display(int days) {
        System.out.println("Vehicle: " + model);
        System.out.println("Days: " + days);
        System.out.println("Total cost: " + calculateCost(days));
    }
}
public class VehicleRental {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Vehicle model: ");
        String model = in.nextLine();
        System.out.print("Daily rate: ");
        double rate = in.nextDouble();
        System.out.print("Rental days: ");
        int days = in.nextInt();

        if (rate <= 0 || days <= 0) System.out.println("Invalid input");
        else new RentalVehicle(model, rate).display(days);
        in.close();
    }
}
