class Counter {
    static int count = 0;
    final int id;

    Counter(int id) {
        this.id = id;
        count++;
    }
}
public class StaticAndFinal {
    public static void main(String[] args) {
        Counter a = new Counter(1);
        Counter b = new Counter(2);
        System.out.println("Objects: " + Counter.count);
        System.out.println("First ID: " + a.id);
        System.out.println("Second ID: " + b.id);
    }
}
