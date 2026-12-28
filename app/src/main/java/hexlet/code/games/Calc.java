// Игра "калькулятор"
package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Calc {
    private static final Random random = new Random();
    private static final int ROUNDS = 3; // кол-во раундов, чтобы выйграть

    public static void calcGame(Scanner scanner, String name) {
        String[][] rounds = new String[ROUNDS][2];

        for (var i = 0; i < ROUNDS; i++) {
            int num1 = random.nextInt(20) + 1; // Случайное число
            int num2 = random.nextInt(10) + 1; // Случайное число
            int result = 0;
            int operator = random.nextInt(3);
            String operat = ""; // Запишется нужный оператор +, - или *

            switch (operator) {
                case 0:
                    operat = "+";
                    result = num1 + num2;
                    break;
                case 1:
                    operat = "-";
                    result = num1 - num2;
                    break;
                case 2:
                    operat = "*";
                    result = num1 * num2;
                    break;
            }

            rounds[i][0] = num1 + " " + operat + " " + num2; // вопрос
            rounds[i][1] = String.valueOf(result); // правильный ответ
        }

        Engine.start("What is the result of the expression?", rounds, scanner, name);
    }
}
