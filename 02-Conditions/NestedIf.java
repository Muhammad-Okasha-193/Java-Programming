import java.util.Scanner;

public class NestedIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        System.out.print("Do you have an ID? (true/false): ");
        boolean hasID = input.nextBoolean();

        if (age >= 18) {
            if (hasID) System.out.println("You can enter");
            else System.out.println("Please bring your ID");
        } else {
            System.out.println("You are too young");
        }
        input.close();
    }
}
