package dev.maria.game;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Угадай число от 1 до 100");

        int userNumber;
        int attempts = 0;

        while (true) {

            userNumber = scanner.nextInt();
            attempts++;

            if (userNumber == game.getSecretNumber()) {
                System.out.println("Ты угадал!");
                System.out.println("Загаданное число: " + game.getSecretNumber());
                System.out.println("Количество попыток: " + attempts);
                break;
            } else if (userNumber < game.getSecretNumber()) {
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else {
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            }
        }
    }
}