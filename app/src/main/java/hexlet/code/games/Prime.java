package hexlet.code.games;

import java.util.Random;

public class Prime implements Game {
    private final Random random = new Random();
    private int number;

    public String getRules() {
        return "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    }

    public String getQuestion() {
        number = random.nextInt(50);
        return String.valueOf(number);
    }

    public String getCorrectAnswer() {
        if (number < 2) {
            return "no";
        }

        for (var i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                return "no";
            }
        }
        return "yes";
    }
}
