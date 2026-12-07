import java.util.Scanner;

public class ATM_Simulation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 5000;
        int choice;

        do {
            System.out.println("\\n1. Check balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Balance: " + balance);
            } else if (choice == 2) {
                System.out.print("Deposit amount: ");
                double amount = input.nextDouble();
                if (amount > 0) balance += amount;
                else System.out.println("Invalid amount");
            } else if (choice == 3) {
                System.out.print("Withdrawal amount: ");
                double amount = input.nextDouble();
                if (amount > 0 && amount <= balance) balance -= amount;
                else System.out.println("Invalid amount or insufficient balance");
            } else if (choice != 4) {
                System.out.println("Invalid choice");
            }
        } while (choice != 4);

        System.out.println("Thank you");
        input.close();
    }
}
