import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        String playAgain;

        System.out.println("=== Welcome to Guess the Number Game ===");

        do {
            int numberToGuess = rand.nextInt(100) + 1; // Random number 1–100
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessed = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    guessed = true;
                    int points = (maxAttempts - attempts + 1) * 10; // More points for fewer tries
                    totalScore += points;
                    System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                    System.out.println("You earned " + points + " points!");
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessed) {
                System.out.println("❌ You've run out of attempts! The number was: " + numberToGuess);
            }

            System.out.println("Your total score: " + totalScore);

            System.out.print("Do you want to play another round? (yes/no): ");
            playAgain = sc.next().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("\n=== Game Over ===");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thanks for playing! 😊");

        sc.close();
    }
}
