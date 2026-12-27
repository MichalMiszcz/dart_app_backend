package com.example.dartappbackend.game;

import java.util.ArrayList;
import java.util.List;

public class Match {
    private final ArrayList<PlayerScore> players = new ArrayList<>();
    private final GameConfig gameConfig;
    private final List<Integer> possibleStartingScores = List.of(101, 201, 301, 401, 501);

    private boolean matchFinished;

    private int currentPlayerId;
    private int startingPlayerId;
    private PlayerScore winner;

    public Match(GameConfig gameConfig) {
        checkConfig(gameConfig);

        this.gameConfig = gameConfig;

        for (int i = 0; i < gameConfig.numberOfPlayers(); i++) {
            players.add(new PlayerScore(gameConfig.startingScore()));
        }

        matchFinished = false;
        currentPlayerId = 0;
    }

    private void checkConfig(GameConfig gameConfig) {
        if (gameConfig.numberOfPlayers() < 1 || gameConfig.numberOfPlayers() > 99) {
            throw new IllegalArgumentException("There must be between 1 and 99 players");
        }

        if (!possibleStartingScores.contains(gameConfig.startingScore())) {
            throw new IllegalArgumentException("Starting score must be one of following: " + possibleStartingScores);
        }

        if (gameConfig.legsToWinSet() < 1 || gameConfig.legsToWinSet() > 5) {
            throw new IllegalArgumentException("Legs to win set can have values from 1 to 5");
        }

        if (gameConfig.setsToWinMatch() < 1 || gameConfig.setsToWinMatch() > 5) {
            throw new IllegalArgumentException("Sets to win match can have values from 1 to 5");
        }
    }

    private void checkIfPlayerWon(PlayerScore playerScore) {
        if (playerScore.getSets() >= gameConfig.setsToWinMatch()){
            matchFinished = true;
            winner = playerScore;
        }
    }

    public PlayerScore getWinner() {
        return winner;
    }

    public boolean isMatchFinished() { return matchFinished; }

    private void newSet() {
        for (PlayerScore player : players){
            player.newSet();
        }
    }

    private boolean checkIfPlayerWonSet(PlayerScore playerScore){
        if (playerScore.getLegs() >= gameConfig.legsToWinSet()){
            playerScore.setWon();
            newSet();
            checkIfPlayerWon(playerScore);
            return true;
        }
        return false;
    }

    private void newLeg() {
        for (PlayerScore player : players){
            player.newLeg();
        }
    }

    private boolean checkIfPlayerWonLeg(PlayerScore playerScore) {
        if (playerScore.getRemaining() == 0){
            playerScore.legWon();
            if (!checkIfPlayerWonSet(playerScore)) {
                newLeg();
            }
            return true;
        }
        return false;
    }


    public void submitThrow(int points) {
        if (matchFinished) {
            throw new IllegalStateException("The match is already finished");
        }

        PlayerScore currentPlayer = players.get(currentPlayerId);
        currentPlayer.submitThrow(points);

        boolean legWon = checkIfPlayerWonLeg(currentPlayer);

        if (legWon || currentPlayer.getThrowsNumber() == 3) {
            currentPlayer.resetThrows();

            if (legWon) {
                startingPlayerId = (startingPlayerId + 1) % players.size();
                currentPlayerId = startingPlayerId;
            }
            else {
                currentPlayerId = (currentPlayerId + 1) % players.size();
            }
        }
    }

    public void printState() {
        System.out.println(matchFinished ? "=== Match finished ===" : "=== Match in progress ===");

        for (int i = 0; i < players.size(); i++) {
            PlayerScore player = players.get(i);
            String marker = !matchFinished && i == currentPlayerId ? "> " : "  ";

            System.out.println(marker + "Player " + (i + 1)
                    + " | remaining: " + player.getRemaining()
                    + " | legs: " + player.getLegs()
                    + " | sets: " + player.getSets()
                    + " | throws: " + player.getThrowsNumber());
        }
    }

    public ArrayList<PlayerScore> getPlayers() {
        return players;
    }

    public int getCurrentPlayerId() { return currentPlayerId; }
}
