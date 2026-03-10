package dev.maria.game;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        int bestResult = Integer.MAX_VALUE;
        int attempts = 0;

        System.out.println("Угадай число от 1 до 100");

        while (true) {

            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("RESULT")) {
                System.out.println("Текущие попытки: " + attempts);
                System.out.println("Лучший результат: пока нет игр");
                continue;
            }

            int userNumber;

            try {
                userNumber = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите число или RESULT");
                continue;
            }

            attempts++;

            if (userNumber == game.getSecretNumber()) {
                System.out.println("Ты угадал!");
                System.out.println("Загаданное число: " + game.getSecretNumber());
                System.out.println("Количество попыток: " + attempts);

                if (attempts < bestResult) {
                    bestResult = attempts;
                }

                System.out.println("Лучший результат: " + bestResult);
                break;

            } else if (userNumber < game.getSecretNumber()) {
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else {
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            }
        }
        scanner.close();
    }
}