// Игра "Проверка на четность"
package hexlet.code.games;

import java.util.Random;

public class Even implements Game {
    private final Random random = new Random();
    private int number;

    public String getRules() {
        return "Answer 'yes' if the number is even, otherwise answer 'no'.";
    }

    public String getQuestion() {
        number = random.nextInt(100) + 1;
        return String.valueOf(number);
    }

    public String getCorrectAnswer() {
        if (number % 2 == 0) {
            return "yes";
        } else {
            return "no";
        }
    }
}
