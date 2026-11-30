import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int  min = 1;
        int max = 100;
        int randomNumber = random.nextInt(min,max);

        System.out.println("NUMBER GUESSING GAME");
        System.out.printf("Guess the number between %d-%d: \n", min, max);


        do {
            System.out.print("Enter a guess:");
            guess = sc.nextInt();
            attempts++;

            if (guess < randomNumber)
            {
                System.out.println("Too Low!!");
            }else if (guess > randomNumber)
            {
                System.out.println("Too High!!");
            }else
            {
                System.out.println("Correct, the number was: " +randomNumber);
                System.out.println("Number of attempts: " +attempts);
                System.out.println("You Won The Game!!");
            }
        }while (guess != randomNumber);
        sc.close();
    }
}
