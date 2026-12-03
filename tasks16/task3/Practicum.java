package lesson16.task3;

public class Practicum {
    public static void main(String[] args) {
        FindRepeats check = new FindRepeats();
        int count = check.numberOfRepeats("раз, раз, раз", "раз");
        System.out.println(count);
        System.out.println(check.numberOfRepeats("раз два три, раз два три", "раз")); // 2
        System.out.println(check.numberOfRepeats("Hello, world!", "goodbye"));        // 0
    }
}
