package com.example.dartappbackend.game;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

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
        assertEquals(40, players.getFirst().getRemaining());
        assertEquals(41, players.get(1).getRemaining());
    }

    @Test
    void scoreResetAfterLeg() {
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(60);
        match.submitThrow(41);

        assertEquals(gameConfig.startingScore(), players.getFirst().getRemaining());
    }

    @Test
    void resetScoreAfterBust() {
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(60);
        match.submitThrow(60);

        assertEquals(gameConfig.startingScore(), players.get(1).getRemaining());
        assertEquals(0, match.getCurrentPlayerId());
    }

    @Test
    void changingPlayerAfterLeg() {
        assertEquals(0, match.getCurrentPlayerId());

        match.submitThrow(60);
        match.submitThrow(41);

        assertEquals(1, match.getCurrentPlayerId());

        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(21);

        assertEquals(gameConfig.startingScore(), players.getFirst().getRemaining());

        match.submitThrow(60);
        match.submitThrow(41);

        assertEquals(0, match.getCurrentPlayerId());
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
        assertEquals(0, players.getFirst().getLegs());
        assertEquals(0, players.get(1).getLegs());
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
        match.submitThrow(41);

        assertTrue(match.isMatchFinished());
        assertEquals(match.getWinner(), players.getFirst());

        assertThrows(IllegalStateException.class, () -> match.submitThrow(41));
    }

    @Test
    void gameConfigTest() {
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(0, 501, 1, 2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 500, 1, 2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 0, 1, 2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 501, 6, 2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 501, 0, 2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 501, 1, -2)));
        assertThrows(IllegalArgumentException.class, () -> new Match(new GameConfig(1, 501, 1, 7)));
    }
}
