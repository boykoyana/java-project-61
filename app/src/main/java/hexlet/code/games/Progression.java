package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Progression {
    private static final Random random = new Random();
    private static final int length = 10; // длина прогрессии
    private static final int ROUNDS = 3; // кол-во раундов, чтобы выйграть

    public static void progrGame(Scanner scanner, String name) {
        String[][] rounds = new String[ROUNDS][2];

        for (var i = 0; i < ROUNDS; i++) {
            int start = random.nextInt(20) + 1;
            int step = random.nextInt(9) + 1; // шаг в прогрессии
            int hideIndex = random.nextInt(length); // индекс числа, которое скроем
            String result = "";
            int correctAnswer = start + hideIndex * step;

            for (int index = 0; index < length; index++) {
                int currentElement = start + index * step;
                if (index == hideIndex) {
                    result += ".." + " ";
                } else {
                    result += +currentElement + " ";
                }
            }
            rounds[i][0] = result; // вопрос
            rounds[i][1] = String.valueOf(correctAnswer); // правильный ответ
        }

        Engine.start("What number is missing in the progression?", rounds, scanner, name);
    }
}
