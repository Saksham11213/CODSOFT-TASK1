
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        int rounds = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("================================");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == secretNumber) {
                    System.out.println("Congratulations! Your guess is correct!");
                    System.out.println("You guessed it in " + attempts + " attempts.");
                    score++;
                    guessedCorrectly = true;
                    break;
                } 
                else if (guess < secretNumber) {
                    System.out.println("Too low! Try a higher number.");
                } 
                else {
                    System.out.println("Too high! Try a lower number.");
                }

                System.out.println("Attempts remaining: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("\nSorry! You have used all your attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }

            rounds++;

            System.out.println("\n========== GAME SCORE ==========");
            System.out.println("Rounds played: " + rounds);
            System.out.println("Rounds won: " + score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("\n================================");
        System.out.println("         FINAL SCORE");
        System.out.println("================================");
        System.out.println("Total rounds: " + rounds);
        System.out.println("Rounds won: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}
