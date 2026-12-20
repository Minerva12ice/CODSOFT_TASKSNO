import java.util.Random;
import java.util.Scanner;

/**
 * CodSoft Java Development Internship — Task 1: Number Game.
 * The player guesses a randomly generated number between 1 and 100.
 */
public class NumberGame {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int roundsWon = 0;
        int roundsPlayed = 0;
        boolean playAgain = true;

        System.out.println("=================================");
        System.out.println("          NUMBER GAME");
        System.out.println("=================================");
        System.out.println("Guess the number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts per round.");

        while (playAgain) {
            int target = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
            int attempts = 0;
            boolean guessedCorrectly = false;
            roundsPlayed++;

            System.out.println("\n--- Round " + roundsPlayed + " ---");

            while (attempts < MAX_ATTEMPTS && !guessedCorrectly) {
                System.out.print("Enter your guess (" + (MAX_ATTEMPTS - attempts)
                        + " attempts left): ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a whole number.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();

                if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                    System.out.println("Please enter a number from 1 to 100.");
                    continue;
                }

                attempts++;

                if (guess == target) {
                    guessedCorrectly = true;
                    roundsWon++;
                    System.out.println("Correct! You guessed the number in "
                            + attempts + " attempt(s).");
                } else if (guess < target) {
                    System.out.println("Too low. Try a higher number.");
                } else {
                    System.out.println("Too high. Try a lower number.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("No attempts left. The correct number was " + target + ".");
            }

            System.out.print("\nWould you like to play another round? (yes/no): ");
            String answer = scanner.next().trim();
            playAgain = answer.equalsIgnoreCase("yes")
                    || answer.equalsIgnoreCase("y");
        }

        System.out.println("\n========== FINAL SCORE ==========");
        System.out.println("Rounds played : " + roundsPlayed);
        System.out.println("Rounds won    : " + roundsWon);
        System.out.println("Rounds lost   : " + (roundsPlayed - roundsWon));
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
