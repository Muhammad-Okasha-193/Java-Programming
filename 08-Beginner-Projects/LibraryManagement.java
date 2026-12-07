import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();
        int choice;

        do {
            System.out.println("\\n1. Add book");
            System.out.println("2. Show books");
            System.out.println("3. Search book");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Book name: ");
                books.add(input.nextLine());
                System.out.println("Book added");
            } else if (choice == 2) {
                if (books.isEmpty()) System.out.println("No books available");
                else for (String book : books) System.out.println(book);
            } else if (choice == 3) {
                System.out.print("Search name: ");
                String search = input.nextLine();
                if (books.contains(search)) System.out.println("Book found");
                else System.out.println("Book not found");
            } else if (choice != 4) {
                System.out.println("Invalid choice");
            }
        } while (choice != 4);

        input.close();
    }
}
