import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = new String[3];
        int[] marks = new int[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter student name: ");
            names[i] = input.nextLine();
            System.out.print("Enter marks: ");
            marks[i] = input.nextInt();
            input.nextLine();
        }

        System.out.println("\\nStudent Results");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " - " + marks[i]);
        }
        input.close();
    }
}
