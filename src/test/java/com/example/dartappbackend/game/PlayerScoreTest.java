package com.example.dartappbackend.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class PlayerScoreTest {

    @Test
    void turnSubtractsPoints(){
        PlayerScore score = new PlayerScore(501);
        score.submitTurn(180);

        assertEquals(321, score.getRemaining());
    }

    @Test
    void bustKeepsPreviousScore(){
        PlayerScore score = new PlayerScore(19);
        score.submitTurn(20);

        assertEquals(19, score.getRemaining());
    }

    @Test
    void zeroWinsTheLeg(){
        PlayerScore score = new PlayerScore(20);
        score.submitTurn(20);

        assertEquals(1, score.getLegs());
    }

    @Test
    void illegalScoreThrowsException(){
        PlayerScore score = new PlayerScore(501);
        assertThrows(IllegalArgumentException.class, () -> score.submitTurn(-10));
        assertThrows(IllegalArgumentException.class, () -> score.submitTurn(181));
    }
}
