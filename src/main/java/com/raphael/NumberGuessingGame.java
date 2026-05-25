package com.raphael;

import com.raphael.service.GameService;
import com.raphael.model.Difficulty;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        GameService gameService = new GameService();

        gameService.displayWelcomeMessage();

        boolean keepPlaying = true;

        while (keepPlaying) {

            Difficulty difficulty =
                    gameService.selectDifficulty(scanner);

            if (difficulty != null) {

                gameService.playGame(
                        scanner,
                        random,
                        difficulty.getChances()
                );
            }

            keepPlaying = gameService.askToPlayAgain(scanner);
        }

        System.out.println("Thanks for playing!");

        scanner.close();
    }
}