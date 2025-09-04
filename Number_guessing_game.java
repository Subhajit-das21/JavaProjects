package Projecttt;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Number_guessing_game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain;

        System.out.println("🎯 Welcome to the Number Guessing Game!");

        do {
            // Choose difficulty level
            int min = 1;
            int max = 100;

            System.out.println("\nChoose difficulty level:");
            System.out.println("1. Easy (1–50)");
            System.out.println("2. Medium (1–100)");
            System.out.println("3. Hard (1–500)");
            System.out.print("Enter choice (1/2/3): ");
            int choice = sc.nextInt();

            if (choice == 1) {
                max = 50;
            } else if (choice == 3) {
                max = 500;
            }

            int secretNumber = ThreadLocalRandom.current().nextInt(min, max + 1);
            int guess;
            int attempts = 0;

            System.out.printf("I have picked a number between %d and %d. Try to guess it!\n", min, max);

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < secretNumber) {
                    System.out.println("🔻 Too low!");
                } else if (guess > secretNumber) {
                    System.out.println("🔺 Too high!");
                } else {
                    System.out.printf("🎉 Correct! You guessed it in %d attempts.\n", attempts);
                }

            } while (guess != secretNumber);

            // Ask to play again
            System.out.print("Do you want to play again? (yes/no): ");
            sc.nextLine(); // clear buffer
            String response = sc.nextLine().trim().toLowerCase();

            playAgain = response.equals("yes") || response.equals("y");

        } while (playAgain);

        System.out.println("👋 Thanks for playing! Goodbye.");
        sc.close();
    }
}
