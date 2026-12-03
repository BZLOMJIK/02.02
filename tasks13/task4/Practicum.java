package lesson13.task4;

import java.util.HashMap;
import java.util.Map;

/** Урок 13. Задание 4. Аналитика заказов пиццерии. */
public class Practicum {
    private Map<String, Integer> orders = new HashMap<>();

    public static void main(String[] args) {
        Practicum pizzeria = new Practicum();
        pizzeria.openPizzeria();
        pizzeria.printStatistics();
    }

    private void openPizzeria() {
        newOrder("Леонардо");
        newOrder("Донателло");
        newOrder("Рафаэль");
        newOrder("Леонардо");
        newOrder("Микеланджело");
        newOrder("Шреддер");
        newOrder("Донателло");
    }

    private void newOrder(String clientName) {
        // getOrDefault учитывает уже сделанные ранее заказы
        orders.put(clientName, orders.getOrDefault(clientName, 0) + 1);
    }

    private void printStatistics() {
        int total = 0;
        for (Map.Entry<String, Integer> entry : orders.entrySet()) {
            System.out.println("Заказов от " + entry.getKey() + ": " + entry.getValue());
            total += entry.getValue();
        }
        System.out.println("Всего заказов: " + total);
    }
}
