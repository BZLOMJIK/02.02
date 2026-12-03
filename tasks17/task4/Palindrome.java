package lesson17.task4;

/** Урок 17. Задание 4. Проверка слова на палиндром. */
public class Palindrome {

    public boolean isPalindromeWord(String str) {
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString().equals(str);
    }

    public static void main(String[] args) {
        Palindrome palindrome = new Palindrome();
        System.out.println(palindrome.isPalindromeWord("казак"));  // true
        System.out.println(palindrome.isPalindromeWord("комок"));  // true
        System.out.println(palindrome.isPalindromeWord("привет")); // false
    }
}
