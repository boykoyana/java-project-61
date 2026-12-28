package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static void start(String rules, String[][] rounds, Scanner scanner, String name) {
        System.out.println(rules);

        for (String[] round : rounds) {
            String question = round[0];
            String correctAnswer = round[1];

            System.out.print("Question: " + question + "\nYour answer: ");
            String answer = scanner.nextLine();

            // Проверка формата ответа для игры Even и Prime
            if (correctAnswer.equalsIgnoreCase("no") || correctAnswer.equalsIgnoreCase("yes")) {
                if (!(answer.equalsIgnoreCase("no")) & !(answer.equalsIgnoreCase("yes"))) {
                    System.out.println("Invalid format. Enter 'yes' or 'no'.\n");
                    return;
                }
            }

            // Проверка ответа игрока с правильным ответом
            if (answer.equalsIgnoreCase(correctAnswer)) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        "'"
                                + answer
                                + "' is the wrong answer ;(. The correct answer was '"
                                + correctAnswer
                                + "'.");
                System.out.println("Let's try again, " + name + "!\n");
                return;
            }
        }
        System.out.println("Congratulations, " + name + "!\n");
        return;
    }
}
