import java.util.Scanner;

abstract class Shape {
    abstract double area();
}
class Circle extends Shape {
    double radius;
    Circle(double radius) { this.radius = radius; }
    double area() { return Math.PI * radius * radius; }
}
class Rectangle extends Shape {
    double length, width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    double area() { return length * width; }
}
public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("1. Circle  2. Rectangle");
        int choice = in.nextInt();
        Shape shape;

        if (choice == 1) {
            System.out.print("Radius: ");
            shape = new Circle(in.nextDouble());
            System.out.println("Area: " + shape.area());
        } else if (choice == 2) {
            System.out.print("Length and width: ");
            shape = new Rectangle(in.nextDouble(), in.nextDouble());
            System.out.println("Area: " + shape.area());
        } else {
            System.out.println("Invalid choice");
        }
        in.close();
    }
}
