package lesson17.task6;

import java.util.ArrayList;
import java.util.List;

/** Урок 17. Задание 6. Обратное преобразование: строки чека оценок в компактную запись. */
public class GradesReversed {

    private String gradeStringToInt(String grade) {
        switch (grade) {
            case "Безупречно": {
                return "5";
            }
            case "Потрясающе": {
                return "4";
            }
            case "Восхитительно": {
                return "3";
            }
            case "Прекрасно": {
                return "2";
            }
            default:
                return "1";
        }
    }

    public String serializeGrades(String[] grades) {
        List<String> records = new ArrayList<>();

        for (String line : grades) {
            // формат: "Имя Фамилия предмет — Оценка", элемент с индексом 3 — это тире
            String[] parts = line.split(" ");
            String name = parts[0].toLowerCase();
            String surname = parts[1].toLowerCase();
            String subject = parts[2].toLowerCase();
            String grade = gradeStringToInt(parts[4]);
            records.add(String.join(",", name, surname, subject, grade));
        }

        return String.join(";", records);
    }

    public static void main(String[] args) {
        String[] grades = {
                "Вероника Чехова физика — Безупречно",
                "Анна Строкова математика — Потрясающе",
                "Иван Петров геометрия — Безупречно"
        };
        System.out.println(new GradesReversed().serializeGrades(grades));
    }
}
