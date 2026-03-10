package dev.maria.game;

import java.util.Random;

public class Game {

    private final int secretNumber;

    public Game() {
        Random random = new Random();
        this.secretNumber = random.nextInt(100) + 1;
    }

    public int getSecretNumber() {
        return secretNumber;
    }
}
