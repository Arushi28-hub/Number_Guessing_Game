import java.util.Scanner;
import java.util.Random;

public class numberGuessingGame {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int number = rand.nextInt(100) + 1; // Generates number between 1-100
        int user_Guess = -1;
        int attempts = 0;
        
        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("I've selected a number from 1 to 100. Try to guess it in minimum attempts!");
        
        while (user_Guess != number) {
            System.out.println("Enter your guess: ");
            user_Guess = sc.nextInt();
            attempts++;

            if (user_Guess < number) {
                System.out.println("Too low! Try a higher number...");
            } else if (user_Guess > number) {
                System.out.println("Too high! Try a lower number...");
            }
        }
        
        System.out.println("Congratulations! You guessed the correct number " + number + " in " + attempts + " attempts!");
        sc.close();
    }
}