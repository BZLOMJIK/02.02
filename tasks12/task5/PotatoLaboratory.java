package lesson12.task5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Урок 12. Задание 5. Отбор картофелин для эксперимента. */
public class PotatoLaboratory {

    public static void main(String[] args) {
        List<Potato> potatoes = List.of(
                new Potato(1, 30, 30, 30),
                new Potato(2, 35, 31, 35),
                new Potato(3, 40, 35, 44),
                new Potato(4, 28, 44, 41),
                new Potato(5, 33, 23, 30),
                new Potato(6, 35, 33, 33),
                new Potato(7, 38, 41, 24)
        );

        List<Potato> fourUnderExperiment = findPotatoesForExperiment(potatoes);

        System.out.println("Картофелины для эксперимента: " + fourUnderExperiment);
    }

    private static List<Potato> findPotatoesForExperiment(List<Potato> potatoes) {
        // изменяемая копия исходного списка
        List<Potato> sorted = new ArrayList<>(potatoes);
        Collections.sort(sorted);

        List<Potato> result = new ArrayList<>();
        // две самые маленькие
        result.add(sorted.get(0));
        result.add(sorted.get(1));
        // две самые большие — в порядке от меньшей к большей
        result.add(sorted.get(sorted.size() - 2));
        result.add(sorted.get(sorted.size() - 1));

        return result;
    }
}
