import java.util.LinkedList;
import java.util.Queue;

public class QueueBasics {
    public static void main(String[] args) {
        Queue<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Front: " + numbers.peek());
        numbers.remove();
        System.out.println("New front: " + numbers.peek());
    }
}
