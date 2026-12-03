package lesson13.task1;

import java.util.HashMap;
import java.util.Map;

/** Урок 13. Задание 1. Прогноз населения города с проверкой наличия ключа. */
public class Practicum {
    public static void main(String[] args) {
        Map<String, Integer> citiesPopulation = new HashMap<>();
        citiesPopulation.put("Москва", 12_655_050);
        citiesPopulation.put("Лондон", 8_961_989);
        citiesPopulation.put("Нью-Йорк", 8_804_190);

        String city = "Париж";
        // проверяем наличие ключа, иначе get() вернёт null и будет NullPointerException
        if (citiesPopulation.containsKey(city)) {
            Integer cityPopulation = citiesPopulation.get(city);
            System.out.println("Через 1 год население города " + city + " будет: "
                    + (int) (cityPopulation * 1.01));
        } else {
            System.out.println("Нет данных о населении города " + city);
        }
    }
}
