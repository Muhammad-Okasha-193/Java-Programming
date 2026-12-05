import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame{
    public static void main(String[] args) {
        Random rand = new Random();

        Scanner sc = new Scanner(System.in);
        int Guess = 0;
        int min = 1;
        int max= 30;
        int attempts = 0;
        int secretNo = rand.nextInt(max - min + 1) + min;
       
        do {
          
        System.out.print("Enter Your Guess: ");
        Guess = sc.nextInt();
        sc.nextLine();
        if(Guess > secretNo){
            System.out.println("Too High...");
        }
        else if(Guess < secretNo){
            System.out.println("Too Low...");
        }

        else{
            System.out.print("You Won!!!");
        }
        attempts++;

    } while (attempts <= 5 && Guess != secretNo);
    
     if (Guess != secretNo) {
            System.out.println("You tried well... Try next time! The secret number was " + secretNo);
        }
    sc.close();
    }
}