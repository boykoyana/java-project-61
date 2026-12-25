package hexlet.code;

import hexlet.code.games.*;
import java.util.Scanner;

public class Engine {
    private static final int ROUNDS = 3; // кол-во раундов для победы

    public void start(Scanner scanner, Cli cli, Game game) {
        cli.handleInput(scanner);
        System.out.println(game.getRules());

        int numRounds = 0; // Кол-во пройденных раундов
        while (numRounds < ROUNDS) {
            System.out.print("Question: " + game.getQuestion() + "\nYour answer: ");
            String answer = scanner.nextLine();
            String correctAnswer = game.getCorrectAnswer();

            // Проверка ответа игрока с правильным ответом
            if (answer.equalsIgnoreCase(correctAnswer)) {
                System.out.println("Correct!");
                numRounds++;
            } else {
                System.out.println(
                        "'"
                                + answer
                                + "' is the wrong answer ;(. The correct answer was '"
                                + correctAnswer
                                + "'.\nLet's try again, "
                                + cli.getName()
                                + "!\n");
                return;
            }

            // Проверка формата ответа для игры Even
            if (correctAnswer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("yes")) {
                if (!(answer.equalsIgnoreCase("no")) & !(answer.equalsIgnoreCase("yes"))) {
                    System.out.println("Invalid format. Enter 'yes' or 'no'.\n");
                    return;
                }
            }
        }
        System.out.println("Congratulations, " + cli.getName() + "!\n");
        return;
    }
}
