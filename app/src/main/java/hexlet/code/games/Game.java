package hexlet.code.games;

public interface Game {
    String getRules(); // возвращает правила игры

    String getQuestion(); // возвращает вопрос - цифру, пример и т.д.

    String getCorrectAnswer(); // возвращает правильный ответ на вопрос
}
