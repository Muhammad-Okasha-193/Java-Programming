import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Double> expenses = new ArrayList<>();
        int choice;

        do {
            System.out.println("\\n1. Add expense");
            System.out.println("2. View total");
            System.out.println("3. View all expenses");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter expense: ");
                double amount = input.nextDouble();
                if (amount > 0) expenses.add(amount);
                else System.out.println("Enter a positive amount");
            } else if (choice == 2) {
                double total = 0;
                for (double expense : expenses) total += expense;
                System.out.println("Total expenses: " + total);
            } else if (choice == 3) {
                for (double expense : expenses) System.out.println(expense);
            } else if (choice != 4) {
                System.out.println("Invalid choice");
            }
        } while (choice != 4);

        input.close();
    }
}
