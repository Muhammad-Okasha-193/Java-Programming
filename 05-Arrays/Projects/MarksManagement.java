import java.util.Scanner;

public class MarksManagement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] marks = new int[5];
        int total = 0;
        int highest = -1;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = input.nextInt();
            total += marks[i];

            if (marks[i] > highest) highest = marks[i];
        }

        System.out.println("Total marks: " + total);
        System.out.println("Average: " + (total / 5.0));
        System.out.println("Highest marks: " + highest);
        input.close();
    }
}
