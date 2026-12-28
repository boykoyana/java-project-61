package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Prime {
    private static final Random random = new Random();
    private static final int ROUNDS = 3; // кол-во раундов, чтобы выйграть

    public static void primeGame(Scanner scanner, String name) {
        String[][] rounds = new String[ROUNDS][2];

        for (var i = 0; i < ROUNDS; i++) {
            int number = random.nextInt(50);
            String result = "yes";

            if (number < 2) {
                result = "no";
            }

            for (var index = 2; index <= number / 2; index++) {
                if (number % index == 0) {
                    result = "no";
                }
            }

            rounds[i][0] = String.valueOf(number); // вопрос
            rounds[i][1] = String.valueOf(result); // правильный ответ
        }

        Engine.start(
                "Answer 'yes' if given number is prime. Otherwise answer 'no'.",
                rounds,
                scanner,
                name);
    }
}
