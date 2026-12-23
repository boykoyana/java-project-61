package hexlet.code;

import java.util.Scanner;

public class Cli {
    private String name; // поле для хранения имени

    public void readName(Scanner scanner) {
        this.name = scanner.nextLine();
    }

    // метод для возврата имени
    public String getName() {
        return name;
    }

    public void handleInput(Scanner scanner) {
        System.out.println("\nWelcome to the Brain Games!");
        System.out.print("May I have your name? ");
        readName(scanner);
        System.out.println("Hello, " + getName() + "!");
    }
}
