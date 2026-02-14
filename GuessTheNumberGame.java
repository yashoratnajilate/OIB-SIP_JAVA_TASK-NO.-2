import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int rounds = 0;
        char playAgain;

        System.out.println("=== Welcome to Guess the Number Game ===");

        do {
            rounds++;
            int numberToGuess = random.nextInt(100) + 1; // 1 to 100
            int maxAttempts = 7;
            int attemptsLeft = maxAttempts;
            boolean hasGuessedCorrectly = false;

            System.out.println("\nRound " + rounds + " started!");
            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();

                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    hasGuessedCorrectly = true;
                    int roundScore = attemptsLeft * 10 + 10; // Points based on attempts left
                    totalScore += roundScore;

                    System.out.println("🎉 Correct! You guessed the number.");
                    System.out.println("You scored " + roundScore + " points this round.");
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!hasGuessedCorrectly) {
                System.out.println("❌ You've used all attempts.");
                System.out.println("The correct number was: " + numberToGuess);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play another round? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\n=== Game Over ===");
        System.out.println("Total Rounds Played: " + rounds);
        System.out.println("Final Score: " + totalScore);

        sc.close();
    }
}
