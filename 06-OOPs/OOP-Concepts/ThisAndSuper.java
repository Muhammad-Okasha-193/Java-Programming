class Parent {
    String label = "Parent field";

    void show() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {
    String label = "Child field";

    void display() {
        System.out.println(this.label);
        System.out.println(super.label);
        super.show();
    }
}

public class ThisAndSuper {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
