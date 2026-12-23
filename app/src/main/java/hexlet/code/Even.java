// Игра "Проверка на четность"
package hexlet.code;

import java.util.Random;
import java.util.Scanner;

public class Even {
    public void startEven(Scanner scanner) {
        Random random = new Random();
        Cli handler = new Cli();
        handler.handleInput(scanner);
        int numRounds = 0; // Кол-во раундов

        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");

        while (numRounds < 3) {
            int number = random.nextInt(); // Случайное число
            System.out.print("Question: " + number + "\nYour answer: ");
            String answer = scanner.nextLine();

            // Проверка на чётность
            boolean numEven = (number % 2) == 0;

            // Проверка ответа
            if (answer.equalsIgnoreCase("yes")) {
                if (numEven) {
                    System.out.println("Correct!");
                    numRounds++;
                } else {
                    System.out.println(
                            "'yes' is the wrong answer ;(. The correct answer was 'no'.\nLet's try again, "
                                    + handler.getName()
                                    + "!");
                    return;
                }
            } else if (answer.equalsIgnoreCase("no")) {
                if (!numEven) {
                    System.out.println("Correct!");
                    numRounds++;
                } else {
                    System.out.println(
                            "'no' is the wrong answer ;(. The correct answer was 'yes'.\nLet's try again, "
                                    + handler.getName()
                                    + "!");
                    return;
                }
            } else {
                System.out.println("Invalid format. Enter 'yes' or 'no'.");
                return;
            }
            if (numRounds == 3) {
                System.out.println("Congratulations, " + handler.getName() + "!");
                return;
            }
        }
        scanner.close();
    }
}
