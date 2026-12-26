package com.example.dartappbackend.game;

import java.util.List;

public record GameState(String id, int currentPlayerId, boolean matchFinished,
                        List<PlayerScore> players) {

    public static GameState from(String id, Match match) {
        return new GameState(id, match.getCurrentPlayerId(),
                match.isMatchFinished(), match.getPlayers());
    }
}
