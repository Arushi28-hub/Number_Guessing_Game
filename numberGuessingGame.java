import java.util.Scanner;
import java.util.Random;

public class numberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int numberToGuess = rand.nextInt(100) + 1;
        int userGuess = -1;
        int attempts = 0;
        final int maxAttempts = 7;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100. Can you guess it?");

        while (userGuess != numberToGuess && attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! Try a higher number.");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try a lower number.");
            }
            
            if (userGuess != numberToGuess && attempts == maxAttempts) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + numberToGuess);
                break;
            }

            if (userGuess == numberToGuess) {
                System.out.println("Congratulations! You've guessed the correct number " + numberToGuess + " in " + attempts + " attempts!");
            }
        }
        sc.close();
    }
}
