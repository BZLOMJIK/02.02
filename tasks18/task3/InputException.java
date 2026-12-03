package lesson18.task3;

/** Проверяемое исключение: ошибка ввода данных. */
public class InputException extends Exception {

    public InputException() {
        super();
    }

    public InputException(final String message) {
        super(message);
    }
}
