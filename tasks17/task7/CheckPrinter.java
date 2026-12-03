package lesson17.task7;

import java.util.Scanner;

/** Урок 17. Задание 7. Вывод чека с выравниванием по левому краю. */
public class CheckPrinter {
    public static void printCheck(String[] items) {
        for (String item : items) {
            String[] parts = item.split(", ");
            // наименование ≤ 8, количество ≤ 5, цена ≤ 6 символов + по два пробела запаса
            System.out.printf("%-10s%-7s%-8s%n", parts[0], parts[1], parts[2]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество записей:");
        int n = Integer.parseInt(scanner.nextLine());
        String[] values = new String[n];
        for (int i = 0; i < n; ++i)
            values[i] = scanner.nextLine();
        printCheck(values);
    }
}
