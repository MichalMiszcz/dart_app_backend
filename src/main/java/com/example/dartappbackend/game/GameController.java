package com.example.dartappbackend.game;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameState create(@RequestBody GameConfig config) {
        return gameService.create(config);
    }

    @GetMapping("/{id}")
    public GameState get(@PathVariable String id) {
        return gameService.get(id);
    }

    @PostMapping("/{id}/throws")
    public GameState submitThrow(@PathVariable String id, @RequestBody ThrowRequest throwRequest) {
        return gameService.submitThrow(id, throwRequest.points());
    }
}
