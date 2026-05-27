import java.util.Random;
import java.util.Scanner;

/*
 * Number Game Project
 * -------------------
 * Features:
 * 1. Random number generation
 * 2. Limited attempts
 * 3. Multiple rounds
 * 4. Score tracking
 * 5. User-friendly console messages
 */

public class NumberGame {

    public static void main(String[] args) {

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Random object to generate random numbers
        Random rand = new Random();

        // Variable to store total score
        int score = 0;

        // Variable to control multiple rounds
        char playAgain;

        System.out.println("==================================");
        System.out.println("      WELCOME TO NUMBER GAME");
        System.out.println("==================================");

        // Loop for multiple rounds
        do {

            // Generate random number between 1 and 100
            int randomNumber = rand.nextInt(100) + 1;

            // Maximum attempts allowed
            int maxAttempts = 5;

            // Variable to check if user guessed correctly
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            // Loop for attempts
            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("\nAttempt " + attempt + " - Enter your guess: ");

                // Input validation
                while (!sc.hasNextInt()) {
                    System.out.print("Invalid input! Please enter a number: ");
                    sc.next();
                }

                int userGuess = sc.nextInt();

                // Compare user's guess
                if (userGuess == randomNumber) {

                    System.out.println("Congratulations! You guessed the correct number!");

                    // Score based on remaining attempts
                    score += (maxAttempts - attempt + 1) * 10;

                    guessedCorrectly = true;
                    break;

                } else if (userGuess > randomNumber) {

                    System.out.println("Too High!");

                } else {

                    System.out.println("Too Low!");
                }
            }

            // If user fails to guess
            if (!guessedCorrectly) {
                System.out.println("\nYou lost this round!");
                System.out.println("The correct number was: " + randomNumber);
            }

            // Display score
            System.out.println("Current Score: " + score);

            // Ask user to play again
            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        // Final message
        System.out.println("\n==================================");
        System.out.println("Thank you for playing!");
        System.out.println("Final Score: " + score);
        System.out.println("==================================");

        // Close scanner
        sc.close();
    }
}