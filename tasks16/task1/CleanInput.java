package lesson16.task1;

/** Урок 16. Задание 1. Обрезка лишних пробелов во вводе пользователя. */
public class CleanInput {
    public String fixString(String str) {
        if (str == null || str.isBlank()) {
            return "Вы ничего не ввели!";
        } else {
            return str.trim();
        }
    }

    public static void main(String[] args) {
        CleanInput cleanInput = new CleanInput();
        System.out.println("[" + cleanInput.fixString("   Привет, мир!   ") + "]");
        System.out.println("[" + cleanInput.fixString("      ") + "]");
        System.out.println("[" + cleanInput.fixString("") + "]");
    }
}
