import java.util.Stack;

public class StackBasics {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack<>();

        numbers.push(10);
        numbers.push(20);
        numbers.push(30);

        System.out.println("Top: " + numbers.peek());
        numbers.pop();
        System.out.println("New top: " + numbers.peek());
    }
}
