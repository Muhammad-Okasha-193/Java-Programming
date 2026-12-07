import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int score = 0;

        System.out.println("1. Which language are you learning?");
        System.out.println("a) Java  b) HTML  c) CSS");
        System.out.print("Answer: ");
        if (input.next().equalsIgnoreCase("a")) score++;

        System.out.println("\\n2. Which keyword creates an object?");
        System.out.println("a) class  b) new  c) public");
        System.out.print("Answer: ");
        if (input.next().equalsIgnoreCase("b")) score++;

        System.out.println("\\nYour score: " + score + "/2");
        input.close();
    }
}
