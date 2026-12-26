package com.example.dartappbackend.game;

import java.util.List;

public record GameState(String id, int currentPlayerId, boolean matchFinished,
                        Integer winnerId, List<PlayerScore> players) {

    public static GameState from(String id, Match match) {
        Integer winnerId = match.isMatchFinished()
                ? match.getPlayers().indexOf(match.getWinner())
                : null;

        return new GameState(id, match.getCurrentPlayerId(),
                match.isMatchFinished(), winnerId, match.getPlayers());
    }
}
