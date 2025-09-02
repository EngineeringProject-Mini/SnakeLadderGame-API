package snakeandladdergame;

import org.springframework.web.bind.annotation.*;
import snakeandladdergame.Game;
import snakeandladdergame.models.*;

import java.util.*;

@RestController
@RequestMapping("/api/snake-ladder")
public class SnakeAndLadderController {

    private Game game;

    // ---------------- CREATE GAME ----------------
    @PostMapping("/create")
    public String createGame(@RequestParam int boardSize,
                             @RequestParam List<String> players) {
        // Default board entities (Snakes & Ladders)
        List<BoardEntity> boardEntities = List.of(
                new Snake(17, 7), new Snake(54, 34),
                new Snake(62, 19), new Snake(98, 79),
                new Ladder(3, 38), new Ladder(24, 33),
                new Ladder(42, 93), new Ladder(72, 84)
        );

        this.game = new Game.Builder()
                .setBoard(boardSize, boardEntities)
                .setPlayers(players)
                .setDice(new Dice(1, 6))
                .build();

        return "Game created with board size " + boardSize + " and players " + players;
    }

    // ---------------- START GAME ----------------
    @PostMapping("/start")
    public String startGame() {
        if (game == null) {
            return "Game not created. Please call /create first.";
        }

        new Thread(game::play).start(); // Run game asynchronously
        return "Game started!";
    }

    // ---------------- GAME STATUS ----------------
    @GetMapping("/status")
    public Map<String, Object> getGameStatus() {
        Map<String, Object> statusMap = new HashMap<>();
        if (game == null) {
            statusMap.put("message", "No game created yet.");
            return statusMap;
        }

        statusMap.put("status", game.getStatus());
        return statusMap;
    }
}
