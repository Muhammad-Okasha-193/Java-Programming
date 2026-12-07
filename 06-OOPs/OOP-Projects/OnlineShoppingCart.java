import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double total() { return price * quantity; }
}
public class OnlineShoppingCart {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1 Add product  2 View cart  3 Checkout  4 Exit");
            choice = in.nextInt();
            in.nextLine();

            if (choice == 1) {
                System.out.print("Product name: ");
                String name = in.nextLine();
                System.out.print("Price: ");
                double price = in.nextDouble();
                System.out.print("Quantity: ");
                int quantity = in.nextInt();
                in.nextLine();

                if (price > 0 && quantity > 0) {
                    cart.add(new Product(name, price, quantity));
                    System.out.println("Added");
                } else System.out.println("Invalid price or quantity");
            } else if (choice == 2 || choice == 3) {
                double sum = 0;
                for (Product p : cart) {
                    System.out.println(p.name + " x " + p.quantity + " = " + p.total());
                    sum += p.total();
                }
                System.out.println("Total: " + sum);
                if (choice == 3) System.out.println("Checkout complete");
            } else if (choice != 4) System.out.println("Invalid choice");
        } while (choice != 4 && choice != 3);
        in.close();
    }
}
