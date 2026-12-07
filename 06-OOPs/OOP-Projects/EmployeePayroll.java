import java.util.Scanner;

class Employee {
    private String name;
    private double monthlySalary;

    Employee(String name, double monthlySalary) {
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    double yearlySalary() {
        return monthlySalary * 12;
    }

    void display() {
        System.out.println("Employee: " + name);
        System.out.println("Monthly: " + monthlySalary);
        System.out.println("Yearly: " + yearlySalary());
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Monthly salary: ");
        double salary = input.nextDouble();

        if (salary < 0)
            System.out.println("Invalid salary");
        else
            new Employee(name, salary).display();
        input.close();
    }
}
