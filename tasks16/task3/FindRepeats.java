package lesson16.task3;

/** Урок 16. Задание 3. Подсчёт числа вхождений подстроки. */
public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;
        while (text.contains(substring)) {
            count++;
            // отбрасываем всё до конца найденного вхождения включительно
            text = text.substring(text.indexOf(substring) + substring.length());
        }
        return count;
    }
}
