package lesson17.task1;

/** Урок 17. Задание 1. Конструктор приветствия на StringBuilder. */
public class Practicum {
    public static void main(String[] args) {

        String start = "Привет! Меня зовут ";

        StringBuilder hello = new StringBuilder();
        hello.append("Руслан");
        hello.append(". Я из города ");
        hello.append("Казань.");

        String asString = start + hello.toString();
        System.out.println(asString);
    }
}
