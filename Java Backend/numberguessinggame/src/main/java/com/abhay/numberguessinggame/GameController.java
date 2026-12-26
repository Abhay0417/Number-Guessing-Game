
package com.abhay.numberguessinggame;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService gameService;

    // Constructor injection
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // API to check the guess
    @PostMapping("/guess")
    public Map<String, Object> checkGuess(
            @RequestBody Map<String, Integer> request) {

        int guess = request.get("guess");

        if (guess < 1 || guess > 100) {
            return Map.of(
                "message", "Enter a number between 1 and 100",
                "attempts", gameService.getAttempts(),
                "won", false
            );
        }

        String message = gameService.checkGuess(guess);

        return Map.of(
            "message", message,
            "attempts", gameService.getAttempts(),
            "won", gameService.isGameWon()
        );
    }

    // API to restart the game
    @PostMapping("/restart")
    public Map<String, Object> restartGame() {

        gameService.restartGame();

        return Map.of(
            "message", "New game started!",
            "attempts", 0,
            "won", false
        );
    }
}
