import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private String title;
    private boolean borrowed;

    Book(String title) {
        this.title = title;
    }

    String getTitle() {
        return title;
    }

    void borrow() {
        if (borrowed)
            System.out.println("Already borrowed");
        else {
            borrowed = true;
            System.out.println("Book borrowed");
        }
    }

    void giveBack() {
        if (!borrowed)
            System.out.println("This book was not borrowed");
        else {
            borrowed = false;
            System.out.println("Book returned");
        }
    }

    void show() {
        System.out.println(title + (borrowed ? " - Borrowed" : " - Available"));
    }
}

public class LibraryBookManager {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Add book  2. Show books  3. Borrow  4. Return  5. Exit");
            choice = in.nextInt();
            in.nextLine();

            if (choice == 1) {
                System.out.print("Title: ");
                books.add(new Book(in.nextLine()));
            } else if (choice == 2) {
                for (Book b : books)
                    b.show();
            } else if (choice == 3 || choice == 4) {
                System.out.print("Exact title: ");
                String title = in.nextLine();
                boolean found = false;
                for (Book b : books) {
                    if (b.getTitle().equalsIgnoreCase(title)) {
                        if (choice == 3)
                            b.borrow();
                        else
                            b.giveBack();
                        found = true;
                        break;
                    }
                }
                if (!found)
                    System.out.println("Book not found");
            } else if (choice != 5) {
                System.out.println("Invalid choice");
            }
        } while (choice != 5);
        in.close();
    }
}
