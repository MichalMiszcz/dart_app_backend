package com.example.dartappbackend.game;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatchTest {

    Match match;
    ArrayList<PlayerScore> players;

    public MatchTest() {
        match = new Match(new GameConfig(2, 101, 3, 1));
        players = match.getPlayers();
    }

    @Test
    void simpleMatchTest() {
        match.submitThrow(60);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);

        assertEquals(1, players.getFirst().getLegs());
        match.printState();
    }

    @Test
    void simpleMatchTest2() {
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(21);
        match.submitThrow(20);
        match.submitThrow(20);
        match.submitThrow(20);

        assertEquals(0, players.getFirst().getLegs());
        match.printState();
    }

}
