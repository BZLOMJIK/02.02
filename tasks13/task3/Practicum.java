package lesson13.task3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Урок 13. Задание 3. Распределение пассажиров по местам в самолёте. */
public class Practicum {
    private static List<String> passengerNames = List.of(
            "Василий Петров",
            "Анна Ягирская",
            "Виктория Сотова",
            "Игорь Серов",
            "Людмила Ульянова"
    );

    public static void main(String[] args) {
        Map<String, Integer> seats = assignSeats(passengerNames);
        System.out.println("Места пассажиров: " + seats);
    }

    public static Map<String, Integer> assignSeats(List<String> passengerNames) {
        Map<String, Integer> seats = new HashMap<>();
        int seat = 1;
        for (String passengerName : passengerNames) {
            seats.put(passengerName, seat);
            seat += 1;
        }
        return seats;
    }
}
