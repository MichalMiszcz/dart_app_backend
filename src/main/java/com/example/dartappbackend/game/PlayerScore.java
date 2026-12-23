package com.example.dartappbackend.game;

public class PlayerScore {
    private final int startScore;
    private int score;
    private int turnScore;
    private int legs;
    private int sets;
    private int throwsNumber;

    public PlayerScore(int score) {
        startScore = score;
        this.score = startScore;
        legs = 0;
        throwsNumber = 0;
    }

    public int getRemaining(){
        return score;
    }

    public int getLegs(){
        return legs;
    }

    public void legWon(){
        legs += 1;
    }

    public void newLeg() {
        score = startScore;
    }

    public int getSets(){ return sets; }

    public void setWon() {
        sets += 1;
    }

    public void newSet() {
        legs = 0;
        newLeg();
    }

    public int getThrowsNumber(){ return throwsNumber; }

    public void resetThrows() {
        throwsNumber = 0;
        turnScore = 0;
    }

    public void submitThrow(int points){
        if (points < 0 || points > 60) {
            throw new IllegalArgumentException("Points can't be negative or higher than 60");
        }

        if (score >= points){
            score -= points;
            turnScore += points;
            throwsNumber += 1;
        }
        else {
            score += turnScore;
            throwsNumber = 3;
        }
    }
}
