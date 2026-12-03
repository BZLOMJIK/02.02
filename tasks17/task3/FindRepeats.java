package lesson17.task3;

/**
 * Урок 17. Задание 3. Подсчёт вхождений подстроки без создания лишних строк:
 * работаем с одним StringBuilder, вместо substring() — delete().
 */
public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;
        StringBuilder sb = new StringBuilder(text);

        int index = sb.indexOf(substring);
        while (index != -1) {
            count++;
            sb.delete(0, index + substring.length());
            index = sb.indexOf(substring);
        }

        return count;
    }

    public static void main(String[] args) {
        FindRepeats check = new FindRepeats();
        System.out.println(check.numberOfRepeats("раз, раз, раз", "раз"));         // 3
        System.out.println(check.numberOfRepeats("раз два три, раз два три", "раз")); // 2
        System.out.println(check.numberOfRepeats("Hello, world!", "goodbye"));     // 0
    }
}
