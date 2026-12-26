// Игра "наибольший общий делитель (НОД)"
package hexlet.code.games;

import java.util.Random;

public class GCD implements Game {
    private final Random random = new Random();
    private int a;
    private int b;
    private String quest;

    public String getRules() {
        return "Find the greatest common divisor of given numbers.";
    }

    public String getQuestion() {
        a = Math.abs(random.nextInt(99) + 1); // Случайное число
        b = Math.abs(random.nextInt(50) + 1); // Случайное число
        quest = a + " " + b;
        return quest;
    }

    public String getCorrectAnswer() {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return String.valueOf(a);
    }
}
