package lesson18.task1;

import java.net.URI;

/** Урок 18. Задание 1. Безопасное преобразование строки в URI. */
public class Practicum {
    public static void main(String[] args) {
        System.out.println(parseStringToURI("https://ya.ru"));
        System.out.println(parseStringToURI("\\\\"));
        System.out.println(parseStringToURI(null));
    }

    public static URI parseStringToURI(final String input) {
        try {
            return new URI(input);
        } catch (Throwable exception) {
            return null;
        }
    }
}
