import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        int rounds = 0;

        boolean playAgain = true;

        while (playAgain) {

            int numberToGuess = rand.nextInt(100) + 1;
            int attempts = 5;
            int guess = 0;

            rounds++;

            System.out.println("Round " + rounds);
            System.out.println("Guess the number between 1 and 100");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess == numberToGuess) {
                    System.out.println("Correct! You guessed the number.");

                    int points = attempts * 10;
                    totalScore += points;

                    System.out.println("You earned " + points + " points.");
                    break;

                } else if (guess > numberToGuess) {
                    System.out.println("Too high!");

                } else {
                    System.out.println("Too low!");
                }

                attempts--;

                System.out.println("Attempts left: " + attempts);
            }

            if (attempts == 0 && guess != numberToGuess) {
                System.out.println("You lost! The number was: " + numberToGuess);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("Do you want to play again? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("no")) {
                playAgain = false;
            }
        }

        System.out.println("Game Over!");
        System.out.println("Final Score: " + totalScore);
    }
}