package lesson16.task2;

/** Урок 16. Задание 2. Текстовый редактор с CapsLock. */
public class TextEditor {

    private boolean isCapsLock = false;

    public void capsLock() {
        isCapsLock = !isCapsLock;
    }

    public void print(String str) {
        if (isCapsLock) {
            System.out.println(str.toUpperCase());
        } else {
            System.out.println(str);
        }
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.print("привет");
        editor.capsLock();
        editor.print("привет");
        editor.capsLock();
        editor.print("привет");
    }
}
