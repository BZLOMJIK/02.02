package lesson15.task1;

import java.util.HashSet;
import java.util.Set;

/** Урок 15. Задание 1. Проверка наличия элемента в множестве. */
public class Practicum {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        cities.add("Москва");

        System.out.println("Есть ли в множестве Москва?");
        System.out.println(cities.contains("Москва"));
    }
}
