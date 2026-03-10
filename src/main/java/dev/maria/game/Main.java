package dev.maria.game;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Угадай число от 1 до 100");

        int userNumber;

        while (true) {

            userNumber = scanner.nextInt();

            if (userNumber == game.getSecretNumber()) {
                System.out.println("Ты угадал!");
                break;
            } else if (userNumber < game.getSecretNumber()) {
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else {
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            }
        }
    }
}