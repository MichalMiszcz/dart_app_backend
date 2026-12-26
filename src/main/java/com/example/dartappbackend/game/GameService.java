package com.example.dartappbackend.game;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final Map<String, Match> games = new ConcurrentHashMap<>();

    public GameState create(GameConfig config){
        String id = UUID.randomUUID().toString();
        Match match = new Match(config);
        games.put(id, match);
        return GameState.from(id, match);
    }

    private Match findMatch(String id) {
        Match match = games.get(id);

        if (match != null) {
            return match;
        } else {
            throw new GameNotFoundException(id);
        }
    }

    public GameState get(String id) {
        Match match = findMatch(id);
        return GameState.from(id, match);
    }

    public GameState submitThrow(String id, int points) {
        Match match = findMatch(id);

        match.submitThrow(points);

        return GameState.from(id, match);
    }

}
