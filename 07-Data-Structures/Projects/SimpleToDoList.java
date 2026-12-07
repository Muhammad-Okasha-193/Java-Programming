import java.util.ArrayList;
import java.util.Scanner;

public class SimpleToDoList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        int choice;

        do {
            System.out.println("\\n1. Add task");
            System.out.println("2. View tasks");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter task: ");
                tasks.add(input.nextLine());
                System.out.println("Task added");
            } else if (choice == 2) {
                if (tasks.isEmpty()) System.out.println("No tasks yet");
                else {
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                }
            } else if (choice != 3) {
                System.out.println("Invalid choice");
            }
        } while (choice != 3);

        input.close();
    }
}
