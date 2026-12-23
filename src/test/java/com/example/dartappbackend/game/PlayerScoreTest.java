package com.example.dartappbackend.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class PlayerScoreTest {

    @Test
    void turnSubtractsPoints(){
        PlayerScore score = new PlayerScore(501);
        score.submitThrow(60);

        assertEquals(441, score.getRemaining());
    }

    @Test
    void bustKeepsPreviousScore(){
        PlayerScore score = new PlayerScore(19);
        score.submitThrow(20);

        assertEquals(19, score.getRemaining());
    }

    @Test
    void illegalScoreThrowsException(){
        PlayerScore score = new PlayerScore(501);
        assertThrows(IllegalArgumentException.class, () -> score.submitThrow(-10));
        assertThrows(IllegalArgumentException.class, () -> score.submitThrow(61));
    }
}
