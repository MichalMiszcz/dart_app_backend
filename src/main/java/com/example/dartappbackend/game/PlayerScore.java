package com.example.dartappbackend.game;

public class PlayerScore {
    private final int startScore;
    private int score;
    private int legs;

    public PlayerScore(int score) {
        startScore = score;
        this.score = startScore;
        legs = 0;
    }

    public int getRemaining(){
        return score;
    }

    public int getLegs(){
        return legs;
    }

    private void legWon(){
        legs += 1;
        score = startScore;
    }

    public void submitTurn(int points){
        if (points < 0 || points > 180) {
            throw new IllegalArgumentException("Points can't be negative or higher than 180");
        }

        if (score > points){
            score -= points;
        }
        else if (score == points){
            legWon();
        }
    }
}
