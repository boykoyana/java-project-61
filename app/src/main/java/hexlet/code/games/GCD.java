// Игра "наибольший общий делитель (НОД)"
package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class GCD {
    private static final Random random = new Random();
    private static final int ROUNDS = 3; // кол-во раундов, чтобы выйграть

    public static void gcdGame(Scanner scanner, String name) {
        String[][] rounds = new String[ROUNDS][2];

        for (var i = 0; i < ROUNDS; i++) {
            int a = Math.abs(random.nextInt(99) + 1); // Случайное число
            int b = Math.abs(random.nextInt(50) + 1); // Случайное число
            rounds[i][0] = a + " " + b; // вопрос

            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }

            rounds[i][1] = String.valueOf(a); // правильный ответ
        }

        Engine.start("Find the greatest common divisor of given numbers.", rounds, scanner, name);
    }
}
