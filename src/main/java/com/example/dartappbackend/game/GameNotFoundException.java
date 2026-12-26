package com.example.dartappbackend.game;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(String id) {
        super("Game with this ID does not exist! ID: " + id);
    }
}
