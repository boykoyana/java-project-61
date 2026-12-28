// Игра "Проверка на четность"
package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Even {
    private static final Random random = new Random();
    private static final int ROUNDS = 3; // кол-во раундов, чтобы выйграть

    public static void evenGame(Scanner scanner, String name) {
        String[][] rounds = new String[ROUNDS][2];

        for (var i = 0; i < ROUNDS; i++) {
            int number = random.nextInt(100) + 1;
            rounds[i][0] = String.valueOf(number); // вопрос
            rounds[i][1] = number % 2 == 0 ? "yes" : "no"; // правильный ответ
        }

        Engine.start(
                "Answer 'yes' if the number is even, otherwise answer 'no'.",
                rounds,
                scanner,
                name);
    }
}
