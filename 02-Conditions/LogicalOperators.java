import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Are you a student? (true/false): ");
        boolean student = sc.nextBoolean();

        if (age >= 18 && student) {
            System.out.println("You are an adult student");
        }

        if (age < 18 || !student) {
            System.out.println("You are either under 18 or not a student");
        }
        sc.close();
    }
}
