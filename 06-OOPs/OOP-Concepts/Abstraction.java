abstract class Vehicle {
    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped");
    }
}
class Car extends Vehicle {
    @Override
    void start() { System.out.println("Car started"); }
}
public class Abstraction {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.stop();
    }
}
