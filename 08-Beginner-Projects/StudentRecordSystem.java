import java.util.ArrayList;
import java.util.Scanner;

class StudentData {
    String name;
    int id;
    double marks;

    StudentData(String name, int id, double marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }
}

public class StudentRecordSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<StudentData> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\\n1. Add student");
            System.out.println("2. Show students");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = input.nextLine();
                System.out.print("ID: ");
                int id = input.nextInt();
                System.out.print("Marks: ");
                double marks = input.nextDouble();
                input.nextLine();
                students.add(new StudentData(name, id, marks));
            } else if (choice == 2) {
                for (StudentData student : students) {
                    System.out.println(student.id + " | " + student.name
                            + " | Marks: " + student.marks);
                }
            } else if (choice != 3) {
                System.out.println("Invalid choice");
            }
        } while (choice != 3);

        input.close();
    }
}
