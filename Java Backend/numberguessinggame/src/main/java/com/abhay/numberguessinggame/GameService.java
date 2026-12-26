
package com.abhay.numberguessinggame;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class GameService {

    private int randomNumber;
    private int attempts;
    private boolean gameWon;

    // Constructor
    public GameService() {
        restartGame();
    }

    // Generate a new random number
    public void restartGame() {
        Random random = new Random();

        randomNumber = random.nextInt(100) + 1;
        attempts = 0;
        gameWon = false;
    }

    // Check the user's guess
    public String checkGuess(int guess) {

        if (gameWon) {
            return "You have already won! Restart the game.";
        }

        attempts++;

        if (guess == randomNumber) {
            gameWon = true;
            return "Congratulations! Correct guess!";
        }

        else if (guess < randomNumber) {
            return "Too Low! Try again.";
        }

        else {
            return "Too High! Try again.";
        }
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isGameWon() {
        return gameWon;
    }
}
