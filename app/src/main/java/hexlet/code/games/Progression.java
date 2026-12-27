package hexlet.code.games;

import java.util.Random;

public class Progression implements Game {
    private final Random random = new Random();
    private final int length = 10; // длина прогрессии
    private int start;
    private int step;
    private int hideIndex;

    public String getRules() {
        return "What number is missing in the progression?";
    }

    public String getQuestion() {
        start = random.nextInt(20) + 1;
        step = random.nextInt(9) + 1; // шаг в прогрессии
        hideIndex = random.nextInt(length); // индекс числа, которое скроем
        String result = "";

        for (int index = 0; index < length; index++) {
            int currentElement = start + index * step;
            if (index == hideIndex) {
                result += ".." + " ";
            } else {
                result += +currentElement + " ";
            }
        }
        return result;
    }

    public String getCorrectAnswer() {
        int correctAnswer = start + hideIndex * step;
        return String.valueOf(correctAnswer);
    }
}
