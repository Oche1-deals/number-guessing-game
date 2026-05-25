package com.raphael.service;

import java.util.Random;
import java.util.Scanner;
import com.raphael.model.Difficulty;

public class GameService {

    public void displayWelcomeMessage() {

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
    }

    public Difficulty selectDifficulty(Scanner scanner) {

        System.out.println("\nPlease select the difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");

        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        Difficulty difficulty;

        if (choice == 1) {

            difficulty = Difficulty.EASY;

        }
        else if (choice == 2) {

            difficulty = Difficulty.MEDIUM;

        }
        else if (choice == 3) {

            difficulty = Difficulty.HARD;

        }
        else {

            System.out.println("Invalid choice.");
            return null;
        }

        System.out.println(
                "Great! You selected "
                        + difficulty
                        + " mode."
        );

        System.out.println(
                "You have "
                        + difficulty.getChances()
                        + " chances."
        );

        return difficulty;
    }

    public void playGame(
            Scanner scanner,
            Random random,
            int chances
    ) {

        int secretNumber = random.nextInt(100) + 1;

        int attempts = 0;

        boolean hasWon = false;

        long startTime = System.currentTimeMillis();

        while (attempts < chances) {

            System.out.print("Enter your guess: ");

            int guess = scanner.nextInt();

            if (guess < 1 || guess > 100) {

                System.out.println(
                        "Please enter a number between 1 and 100."
                );

                continue;
            }

            attempts++;

            int remainingChances = chances - attempts;

            if (guess == secretNumber) {

                hasWon = true;

                long endTime = System.currentTimeMillis();

                long totalTime = (endTime - startTime) / 1000;

                System.out.println(
                        "Congratulations! You guessed the correct number in "
                                + attempts + " attempts."
                );

                System.out.println(
                        "Time taken: " + totalTime + " seconds."
                );

                break;
            }
            else if (guess > secretNumber) {

                System.out.println(
                        "Incorrect! The number is less than " + guess
                );

            }
            else {

                System.out.println(
                        "Incorrect! The number is greater than " + guess
                );

            }

            System.out.println(
                    "Remaining chances: " + remainingChances
            );
        }

        if (!hasWon) {

            long endTime = System.currentTimeMillis();

            long totalTime = (endTime - startTime) / 1000;

            System.out.println(
                    "Game Over! You ran out of chances."
            );

            System.out.println(
                    "The correct number was: " + secretNumber
            );

            System.out.println(
                    "Time taken: " + totalTime + " seconds."
            );
        }
    }

    public boolean askToPlayAgain(Scanner scanner) {

        System.out.print("\nDo you want to play again? (y/n): ");

        String answer = scanner.next();

        return answer.equalsIgnoreCase("y");
    }
}