// Игра "калькулятор"
package hexlet.code.games;

import java.util.Random;

public class Calc implements Game {
    private final Random random = new Random();
    private int result;
    private String quest;

    public String getRules() {
        return "What is the result of the expression?";
    }

    public String getQuestion() {
        int num1 = random.nextInt(20) + 1; // Случайное число
        int num2 = random.nextInt(10) + 1; // Случайное число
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

        quest = num1 + " " + operat + " " + num2;
        return quest;
    }

    public String getCorrectAnswer() {
        return String.valueOf(result);
    }
}
