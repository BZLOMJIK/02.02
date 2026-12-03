package lesson18.task2;

/** Урок 18. Задание 2. Собственное проверяемое исключение. */
public class UserInputException extends Exception {

    public UserInputException() {
        super();
    }

    public UserInputException(final String message) {
        super(message);
    }
}
