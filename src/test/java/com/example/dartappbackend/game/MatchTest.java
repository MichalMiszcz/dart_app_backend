package com.example.dartappbackend.game;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatchTest {

    Match match;
    ArrayList<PlayerScore> players;
    GameConfig gameConfig;

    public MatchTest() {
        gameConfig = new GameConfig(2, 101, 2, 2);
        match = new Match(gameConfig);
        players = match.getPlayers();
    }

    @Test
    void oneRoundTest() {
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);

        assertEquals(0, players.getFirst().getLegs());
    }

    @Test
    void scoreResetAfterLeg() {
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);

        assertEquals(gameConfig.startingScore(), players.getFirst().getRemaining());
    }

    @Test
    void changingPlayerAfterLeg() {
        assertEquals(0, match.getStartingPlayerId());

        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);

        assertEquals(1, match.getStartingPlayerId());

        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);

        assertEquals(0, match.getStartingPlayerId());
    }

    @Test
    void legWonTest() {
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);

        assertEquals(1, players.getFirst().getLegs());
    }

    @Test
    void setWonTest() {
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);

        assertEquals(1, players.getFirst().getSets());
    }

    @Test
    void matchWonTest() {
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);

        assertTrue(match.isMatchFinished());
        assertEquals(match.getWinner(), players.getFirst());
    }

}
