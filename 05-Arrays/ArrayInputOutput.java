import java.util.Scanner;

public class ArrayInputOutput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number: ");
            numbers[i] = input.nextInt();
        }

        System.out.println("Your numbers are:");
        for (int number : numbers) {
            System.out.println(number);
        }
        input.close();
    }
}
