package lesson16.task4;

/** Урок 16. Задание 4. Первая буква строки — заглавная. */
public class Capitalizator {
    public String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
